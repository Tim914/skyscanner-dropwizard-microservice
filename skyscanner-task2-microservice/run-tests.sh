#!/bin/bash

# 运行测试和打包的脚本
echo "=== 运行测试 ==="
mvn test

echo ""
echo "=== 打包项目 ==="
mvn package

echo ""
echo "=== 打包完成！现在可以启动服务："
echo "java -jar target/skyscanner-microservice-1.0.0.jar server src/main/resources/config.yml"

