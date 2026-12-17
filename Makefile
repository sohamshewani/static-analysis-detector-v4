all:
	@echo 'Running all tests'
	make test

unit_tests:
	@echo 'Running unit tests'
	./mvnw test

test:
	@echo 'Running tests'
	make unit_tests

integration_tests:
	@echo 'Running integration tests'
	./mvnw verify
