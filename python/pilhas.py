class Pilha:
    
    def __init__(self):
        self.itens = []
    def push(self, item):
        self.itens.append(item)
    def pop(self):
        if not self.isEmpty():
            return self.itens.pop()
        return "vazia"
    def peek(self):
        if not self.isEmpty():
            return self.itens[-1]
        return " vazia"

    def isEmpty(self):
        return len(self.itens) == 0
# Teste
p = Pilha()
p.push(5)
p.push(10)
print("Topo:", p.peek())
print("Eliminado:", p.pop())
print("vazia?", p.isEmpty())
