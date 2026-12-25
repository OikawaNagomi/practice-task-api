# Java 25が入ったイメージを土台にする
FROM eclipse-temurin:25-jdk
# コンテナの中の作業場所を/appにする
WORKDIR /app
# PCで作ったアプリ（jar）を、app.jarという名前でコンテナに入れる
COPY build/libs/*-SNAPSHOT.jar app.jar
# アプリが8080番を使うことを示す
EXPOSE 8080
# コンテナが起動したら、アプリを起動する
ENTRYPOINT ["java", "-jar", "app.jar"]