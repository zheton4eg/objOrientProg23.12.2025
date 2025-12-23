//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
//User user = new User("Вася",122);
    Logger fileLogger = new FileLogger();
    Logger dbLogger = new DbLogger();
    fileLogger.log("123");

}
