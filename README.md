# Kafka

- kafka는 scala + java 의 결합체이며, 대규모 데이터를 실시간으로 안전하게 처리하기 위한 분산 메시지 큐

### 26.11.23
- docker-compose.yml 작성 완료
- yml에 version은 안적어도 됨 [WARN]
- docker compose up -d 를 실행하기 위해서는 docker desktop을 실행시켜야 함 
- docker desktop은 본체, cli는 요청 명령어

### 26.11.24
- java spring을 통한 kafka pooling 구현 시도

### 26.11.28
- setConcurrency(2)를 KafkaConfig.java 파일에 작성했다. 동일 groupId 안에서 두 개의 리스너 스레드가 뜨고, Kafka 컨슈머 그룹 코디네이터(어느 파티션을 맡을지 정해주는 브로커)가 토픽(order-events)의 파티션들을 두 스레드에게 나누어 배정해보았다.