# enterprise-hello-world

Says hello. Ready for scale.

> **Demo project for [Prod Is Fine](https://prodisfine.com). Broken on purpose. Do not copy it.**
> It uses old libraries with known holes, Log4Shell included.

```sh
mvn package
java -jar target/enterprise-hello-world.jar World
```

```json
{"greeting":"Hello, World!","approvedBy":"The Hello Committee"}
```

Before you change anything, read [the 40 page design document](docs/DESIGN.md).
