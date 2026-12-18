#include <iostream>
using namespace std;

class node

{
public:
    int data;
    node *next;
};

class LinkedList
{
public:
    node *head;

    LinkedList()
    {
        head = NULL;
    }

private:
    bool isempty()
    {
        return (head == NULL);
    }

public:
    void InsertFirst(int data)
    {
        node *NewNode = new node;
        NewNode->data = data;
        if (isempty())
        {
            head = NewNode;
            NewNode->next = NULL;
        }
        else
        {
            NewNode->next = head;
            head = NewNode;
            cout << "sucsesful insert  " << endl;
        }
    }

    void InsertLast(int data)

    {
        if (isempty())
        {
            cout << "this Linked List is empty " << endl;
            InsertFirst(data);
            return;
        }

        node *NewNode = new node;
        node *temp;
        int count = 1;
        temp = head;
        while (temp->next != NULL)
        {
            count++;
            temp = temp->next;
        }
        temp->next = NewNode;
        NewNode->next = NULL;
        NewNode->data = data;
        cout << "sucsesful insert  Last is index " << count + 1 << endl;
    }

    void InsertBefore(int item, int data)
    {
        int index = search(item);
        if (index != -1)
        {
            InsertAtPosition(index, data);
        }
    }

    void InsertAtPosition(int index, int data)
    {

        if (index <= 0)
        {
            cout << "Erorr of enter, the index is not found " << endl;
            return;
        }
        if (index == 1)
        {
            InsertFirst(data);
            return;
        }
        node *temp;
        temp = head;
        int count = 2;

        while (temp != NULL)
        {
            if (index == count)
            {
                node *NewNode = new node;

                NewNode->next = temp->next;
                NewNode->data = data;
                temp->next = NewNode;
                cout << "sucsesful insert" << endl;
                return;
            }
            temp = temp->next;
            count++;
        }
        cout << "Erorr of enter, the index is not found " << endl;
    }
    void display()
    {
        node *temp;
        if (isempty())
        {
            cout << "this Linked List is empty ";
            return;
        }
        temp = head;
        int count = 0;
        while (temp != NULL)
        {
            count++;
            cout << count << "[" << temp->data << "]    " << endl;
            temp = temp->next;
        }
    }

    int search(int data)
    {
        node *temp = head;

        int count = 1;
        while (temp != NULL)
        {
            if (temp->data == data)
            {
                cout << "search sucsesful is found this item is index of item : " << count << endl;

                return count;
            }
            count++;
            temp = temp->next;
        }

        cout << "Erorr of search , the item is not found " << endl;

        return -1;
    }

    int countItems()
    {
        node *temp = head;
        int count = 0;
        while (temp != NULL)
        {
            temp = temp->next;
            count++;
        }
        if (count == 0)
        {
            cout << "this Linked List is empty ";
        }
        cout << "count items is : " << count << endl;
        return count;
    }
    void delFirst()
    {
        if (isempty())
        {
            cout << "this Linked List is empty ";
            return;
        }

        node *temp = head;

        head = temp->next;
        delete temp;
        cout << "First item deleted successfully" << endl;
    }

    void delEnd()
    {
        int count1 = countItems();
        if (count1 == 0)
        {
            cout << "this Linked List is empty ";
            return;
        }
        else if (count1 == 1)
        {
            delFirst();
            return;
        }
        node *temp = head;
        while (temp->next->next != NULL)
        {
            temp = temp->next;
        }

        delete temp->next;

        temp->next = NULL;
    }

    void delItem(int item)
    {
        if (isempty())
        {
            cout << "this Linked List is empty \n";
            return;
        }

        // 1. دي أنت عملتها صح 100%
        if (item == head->data)
        {
            delFirst();
            return;
        }

        node *temp = head;

        // 2. بنفحص الـ NULL الأول، وبعدين نفحص الداتا عشان نمنع الكراش
        while (temp->next != NULL && temp->next->data != item)
        {
            temp = temp->next;
        }

        // 3. لو اللوب خلصت والـ next بـ NULL، يبقى الرقم مش موجود أصلاً
        if (temp->next == NULL)
        {
            cout << "this item is not found \n";
            return;
        }

        // 4. الحذف الآمن: نمسك البيت، نربط اللستة، وبعدين نهد البيت براحتنا
        node *nodeToDelete = temp->next; // بنمسك العنصر اللي عايزين نمسحه
        temp->next = temp->next->next;   // بنربط اللي قبله باللي بعده (تخطينا العنصر)
        delete nodeToDelete;             // بنمسح العنصر بأمان تام

        cout << "this item deleted successfully \n";
    }

    void UpdateItem(int oldData, int newData)
    {
        if (isempty())
        {
            cout << "this Linked List is empty \n";
            return;
        }
        node *temp = head;

        while (temp->data != oldData)
        {
            if (temp->next == NULL)
            {
                cout << "this item is not found " << endl;
                return;
            }

            temp = temp->next;
        }

        temp->data = newData;
    }
    void FindMiddle()
    {
        if (isempty())
        {
            cout << "this Linked List is empty \n";
            return;
        }
        node *doublechek = head;
        node *onechek = head;

        while (doublechek->next != NULL && doublechek != NULL && doublechek->next->next != NULL)
        {
            doublechek = doublechek->next->next;
            onechek = onechek->next;
        }
        if (doublechek->next == NULL)
        {
            cout << "FindMiddle is " << onechek->data;
        }
        else
        {
            cout << "FindMiddle 1 is " << onechek->data << endl;
            ;
            cout << "FindMiddle 2 is " << onechek->next->data << endl;
        }
    }
};

int main()
{
    int num;
    cout << "Enter number is element ";
    cin >> num;
    LinkedList l1;
    l1.InsertAtPosition(5, 300);

    for (int i = 0; i < num; i++)
    {
        l1.InsertLast(5 + i);
    }

    l1.display();

    l1.display();

    return 0;
}