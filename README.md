To deploy to EC2 install docker on ec2, build the image with
`mvn clean package` and `docker build -t file-api .`
and run `docker run -d -p 8080:8080 file-api`

For S3 we would need to add AWS credentials and add the AWS SDK S3 to the project, inject it to the service and use it.

We can create a terraform module use the AWS official modules de create EC2, S3 and everything else using `terraform apply`
I would monitor the errors, the latency to know if something need to be improved in case of bigger traffic.