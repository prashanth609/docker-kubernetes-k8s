# Docker & Kubernetes Project

## Steps to Run
1. Build JARs:
   ```bash
   mvn clean package -DskipTests
   ```

2. Build & push Docker images:
   ```bash
   docker build -t <dockerhub-username>/microservice-a:1.0 microservice-a/
   docker build -t <dockerhub-username>/microservice-b:1.0 microservice-b/
   docker push <dockerhub-username>/microservice-a:1.0
   docker push <dockerhub-username>/microservice-b:1.0
   ```

3. Apply K8s manifests:
   ```bash
   kubectl apply -f k8s/namespace.yaml
   kubectl apply -f k8s/secret-docker-registry.yaml
   kubectl apply -f microservice-b/k8s/pvc-b.yaml
   kubectl apply -f microservice-b/k8s/rc-microservice-b.yaml
   kubectl apply -f microservice-b/k8s/service-b.yaml
   kubectl apply -f microservice-a/k8s/rc-microservice-a.yaml
   kubectl apply -f microservice-a/k8s/service-a.yaml
   ```

4. Test communication:
   ```bash
   kubectl port-forward svc/microservice-a 8080:8080 -n demo-ns
   curl http://localhost:8080/call-b
   ```
