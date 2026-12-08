# Демонстрация на gRPC услуга

[gRPC](https://en.wikipedia.org/wiki/GRPC) е рамка с отворен код за отдалечено извикване на процедури (RPC), създадена от Google.
Комуникацията се осъществява през [HTTP/2](https://en.wikipedia.org/wiki/HTTP/2), а договорът между клиента и сървъра (услугите и съобщенията)
се описва чрез [Protocol Buffers](https://en.wikipedia.org/wiki/Protocol_Buffers) - езиково-независим, компактен двоичен формат за сериализация на данни.

Примерът реализира услуга `Greeter` с един метод `SayHello`, която връща поздрав към подаденото име.

## Технологии
- [gRPC Java](https://github.com/grpc/grpc-java) - Java имплементация на gRPC.
- [protobuf-maven-plugin](https://www.xolstice.org/protobuf-maven-plugin/) - Maven плъгин, който генерира Java код от `.proto` файлове.

## Билд
```
mvnw clean verify
```

---

## Договор (.proto файл)

Услугата и съобщенията са описани във файл `src/main/proto/helloworld.proto`.

По време на билда Maven плъгинът `protobuf-maven-plugin` извиква компилатора `protoc` и генерира Java класове (`HelloRequest`, `HelloReply`, `GreeterGrpc` и др.) в директория `target/generated-sources/protobuf`.

**Забележка**: Ако средата за разработка не открива генерираните класове, изпълнете билда и маркирайте директориите `target/generated-sources/protobuf/java` и `target/generated-sources/protobuf/grpc-java` като сорс директории.

---

## Стартиране

### gRPC сървър
```
java -cp target/services-grpc-1.0-SNAPSHOT-jar-with-dependencies.jar bg.tusofia.cst.ds.grpc.HelloWorldServer
```
При стартиране приложението принтира `Server started, listening on 50051` и започва да чака за клиентски заявки.

**Забележка**: Вместо да използвате горната команда, може да стартирате клас `bg.tusofia.cst.ds.grpc.HelloWorldServer` директно от средата си за разработка.

### gRPC клиент
В друг терминал изпълнете:
```
java -cp target/services-grpc-1.0-SNAPSHOT-jar-with-dependencies.jar bg.tusofia.cst.ds.grpc.HelloWorldClient
```
При стартиране приложението изпраща заявка към сървъра, принтира получения отговор `Greeting: Hello world` и приключва изпълнението си.

**Забележка**: Вместо да използвате горната команда, може да стартирате клас `bg.tusofia.cst.ds.grpc.HelloWorldClient` директно от средата си за разработка.

### Приключване
След приключване на демонстрацията спрете процеса на gRPC сървъра (например с `Ctrl+C`).
