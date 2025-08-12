# Chain of Responsibility Design Pattern

![chain-of-responsibility](https://github.com/snathrapido/clone-and-play/assets/117074080/02d1076f-5035-42ce-9332-60a3af6bd780)

Chain of Responsibility is a behavioral design pattern that lets you pass requests along a chain of handlers. Upon receiving a request, each handler decides either to process the request or to pass it to the next handler in the chain.

## Implementation steps

![solution1-en](https://github.com/snathrapido/clone-and-play/assets/117074080/6e1036db-bd83-403e-a0d3-98f7e94c45a9)

1. Declare the handler abstract class and describe the signature of a method for handling requests.
2. In the abstract class, create methods to link handlers together and to process the next handler.
3. One by one create handler subclasses and implement their handling methods.
4. Create a chain in your client class and call the its process method.

## Applicability

1.  Use the pattern when it’s essential to execute several steps on an object in a particular order.
2.  Use the CoR pattern when the set of steps and their order can change at runtime.




