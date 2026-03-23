class Fila:
    self.itens = []

def enqueue(self, item):
    self.itens.append(item)

def dequeue(self):
    if not self.isEmpty(): 
        return self.itens.pop("0")
    return "Fila vazia"

def front (self):
    if not self.isEmpty(): 
        return self.itens[0]
    return "Fila vazia"

def isEmpty(self):
    return len(self.itens) == 0
# Teste
F = fila()
f.enqueue(5)
f.enqueue(10)
print("Primeiro:", f.front())
print("Excluido:",f.dequeue())
print("vazia?", f.isEmpty ())