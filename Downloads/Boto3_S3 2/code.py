
"""
Amazon S3 with the Boto3 client
    Step 1  Connect to Amazon S3 with a Boto3 client
    Step 2  Try a bucket name that is already taken (shows the error)
    Step 3  Create a bucket with a unique name
    Step 4  Write a small text file on your computer
    Step 5  Upload the file to the bucket
    Step 6  Download the file under a new name and print it
    Step 7  Delete the file from the bucket
    Step 8  Try to download the deleted file (shows the 404 error)
"""

import boto3
from botocore.exceptions import ClientError

# AWS configuration
AWS_REGION = "us-east-2"

# Assignment information
BUCKET_NAME = "truong-phuc"
FILE_NAME = "truong-phuc"
FILE_CONTENT = "This is AWS Boto3"
DOWNLOAD_NAME = "truong-phuc-s3.txt"


def main():
    print("Step 1: Connect to Amazon S3")

    client = boto3.client("s3", region_name=AWS_REGION)

    print("Client ready.")

    print("\nStep 2: Try a bucket name that is already taken")
    try:
        client.create_bucket(
            Bucket="my-first",
            CreateBucketConfiguration={"LocationConstraint": AWS_REGION}
        )
    except ClientError as error:
        print(error)

    print("\nStep 3: Create a bucket with a unique name")
    response = client.create_bucket(
        Bucket=BUCKET_NAME,
        CreateBucketConfiguration={"LocationConstraint": AWS_REGION}
    )

    print("Bucket name:", BUCKET_NAME)
    print("HTTP status code:", response["ResponseMetadata"]["HTTPStatusCode"])
    print("Location:", response["Location"])

    input("Check the bucket in the AWS Console, then press Enter...")

    print("\nStep 4: Write a small text file")
    with open(FILE_NAME, "w") as file:
        file.write(FILE_CONTENT)

    print("Wrote", FILE_NAME)

    print("\nStep 5: Upload the file to the bucket")
    client.upload_file(
        Filename=FILE_NAME,
        Bucket=BUCKET_NAME,
        Key=FILE_NAME
    )

    print("Uploaded", FILE_NAME, "as", FILE_NAME)

    input("Check the bucket in the AWS Console, then press Enter...")

    print("\nStep 6: Download the file under a new name and print it")
    client.download_file(
        Bucket=BUCKET_NAME,
        Key=FILE_NAME,
        Filename=DOWNLOAD_NAME
    )

    with open(DOWNLOAD_NAME, "r") as file:
        print(file.read())

    print("\nStep 7: Delete the file from the bucket")
    response = client.delete_object(
        Bucket=BUCKET_NAME,
        Key=FILE_NAME
    )

    print("HTTP status code:", response["ResponseMetadata"]["HTTPStatusCode"])

    input("Check the bucket in the AWS Console, then press Enter...")

    print("\nStep 8: Try to download the deleted file")
    try:
        client.download_file(
            Bucket=BUCKET_NAME,
            Key=FILE_NAME,
            Filename=DOWNLOAD_NAME
        )
    except ClientError as error:
        print(error)

    print("\nDone. The empty bucket", BUCKET_NAME, "is still in your account.")


if __name__ == "__main__":
    main()
