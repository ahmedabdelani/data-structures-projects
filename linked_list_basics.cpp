#include <iostream>
using namespace std;

class node
{
public:
    int value;
    node *next;
};

node *head = NULL;

// تمت إعادة تسميتها لأنها تضيف في النهاية
void insert_at_end(int data)
{
    node *new_node = new node;
    new_node->value = data;
    new_node->next = NULL;

    if (head == NULL)
    {
        head = new_node;
    }
    else
    {
        node *last_node = head;
        while (last_node->next != NULL)
        {
            last_node = last_node->next;
        }
        last_node->next = new_node;
    }
}

void insert_first(int data)
{
    node *new_node = new node;
    new_node->value = data;
    new_node->next = head;
    head = new_node;
}

void display_first_item()
{
    if (head != NULL)
        cout << "First item: " << head->value << endl;
    else
        cout << "List is empty!" << endl;
}

void insert_index(int index, int data)
{
    // إذا كان الإندكس 0 أو القائمة فارغة، نضيفه في البداية
    if (index == 0 || head == NULL)
    {
        insert_first(data);
        return;
    }

    node *NewNode = new node;
    NewNode->value = data;
    
    node *temp = head;
    int count = 0;
    
    // نقف عند العنصر الذي يسبق الإندكس المطلوب
    while (temp != NULL && count < index - 1)
    {
        temp = temp->next;
        count++;
    }

    // إذا كان الإندكس أكبر من حجم القائمة
    if (temp == NULL)
    {
        cout << "Index out of bounds!" << endl;
        delete NewNode;
        return;
    }

    NewNode->next = temp->next;
    temp->next = NewNode;
}

void display_end()
{
    if (head == NULL)
    {
        cout << "List is empty!" << endl;
        return;
    }

    node *temp = head;
    int count = 1;
    
    while (temp->next != NULL)
    {
        count++;
        temp = temp->next;
    }

    cout << "Last value: " << temp->value << endl;
    cout << "Count = " << count << endl;
}

void display_index(int index)
{
    node *temp = head;
    int count = 0;
    while (temp != NULL)
    {
        if (count == index)
        {
            cout << "Value at index " << index << " is : " << temp->value << endl;
            return; // الخروج من الدالة بمجرد العثور على القيمة
        }
        count++;
        temp = temp->next;
    }
    cout << "Index not found!" << endl;
}

void display_all()
{
    node *temp = head;
    
    if(temp == NULL){
        cout << "List is empty!" << endl;
        return;
    }

    cout << "Linked List items: ";
    while (temp != NULL)
    {
        cout << temp->value << " ";
        temp = temp->next;
    }
    cout << endl;
}

void dele_index(int index)
{
    // 1. التأكد من أن القائمة ليست فارغة
    if (head == NULL)
    {
        cout << "Error, linked list is empty!" << endl;
        return; // الخروج فوراً لمنع الانهيار
    }

    // 2. حالة خاصة: إذا أردنا حذف العنصر الأول (Index 0)
    if (index == 0)
    {
        node *temp = head; // نحتفظ بالعنصر الأول
        head = head->next; // نحرك الرأس للعنصر الثاني
        delete temp;       // نحذف العنصر الأول من الذاكرة
        return;
    }

    // 3. البحث عن العنصر الذي يسبق العنصر المراد حذفه
    node *temp = head;
    int count = 0;

    // نقف عند الإندكس الذي يسبق الإندكس المطلوب (index - 1)
    // والتأكد أن temp و temp->next ليسا NULL لتجنب الانهيار
    while (temp != NULL && temp->next != NULL && count < index - 1)
    {
        temp = temp->next;
        count++;
    }

    // 4. التأكد من أن الإندكس المطلوب موجود فعلاً وليس خارج النطاق
    if (temp == NULL || temp->next == NULL)
    {
        cout << "Error: Index out of bounds!" << endl;
        return;
    }

    // 5. عملية الحذف الفعلية
    node *node_to_delete = temp->next;        // هذا هو العنصر الذي نريد حذفه
    temp->next = node_to_delete->next;        // نجعل العنصر السابق يؤشر على العنصر التالي
    delete node_to_delete;                    // نحذف العنصر من الذاكرة نهائياً
}
int main()
{
    int data;
    int number;
    cout <<"Enter lenghe Linked List : ";
    cin >>number;
    for(int i = 0; i < number; i++) {
        cout << "Enter the data to insert in linked list: ";
        cin >> data;
        insert_at_end(data);
    }

    display_all();
    dele_index(3);
  display_all();
  

    return 0;
}