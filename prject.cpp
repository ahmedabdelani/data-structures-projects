#include <iostream>
#include <string>
#include <fstream>   // مكتبة الملفات
#include <sstream>   // مكتبة تقطيع النصوص (عشان الـ Excel)
using namespace std;

class node
{
public:
    int id;
    string name;
    float Gpa;
    node *next;

    node()
    {
        id = 0;
        name = "not found";
        Gpa = 0.0;
        next = NULL;
    }
};

class StudentManger
{
private: // الحماية (Encapsulation)
    node *Head;

public:
    StudentManger()
    {
        Head = NULL;
    }

    // 🧹 Destructor: لتنظيف الذاكرة تلقائياً عند إغلاق البرنامج
    ~StudentManger()
    {
        node *temp = Head;
        while (Head != NULL)
        {
            Head = Head->next;
            delete temp;
            temp = Head;
        }
        cout << "\n[System] All memory cleaned successfully! (No Memory Leaks)\n";
    }

    bool isempty()
    {
        return (Head == NULL);
    }

    void insertStudent(int id, string name, float Gpa)
    {
        node *NewNode = new node;
        NewNode->Gpa = Gpa;
        NewNode->id = id;
        NewNode->name = name;

        if (isempty())
        {
            cout << "this is the first student in the class. Added: " << name << endl;
            Head = NewNode;
            NewNode->next = NULL;
        }
        else
        {
            node *temp = Head;
            while (temp->next != NULL)
            {
                temp = temp->next;
            }
            temp->next = NewNode;
            NewNode->next = NULL;
            cout << "successful insert student: " << name << endl;
        }
    }

    void display()
    {
        if (isempty())
        {
            cout << "this class is empty!" << endl;
            return;
        }

        int count = 1;
        node *temp = Head;
        cout << "\n--- All Students ---" << endl;
        while (temp != NULL)
        {
            cout << "Student " << count << " [ Name: " << temp->name << " , GPA: " << temp->Gpa << " , ID: " << temp->id << " ]" << endl;
            count++;
            temp = temp->next;
        }
        cout << "--------------------" << endl;
    }

    void delStudent(int id)
    {
        if (isempty())
        {
            cout << "this class is empty!" << endl;
            return;
        }

        node *temp = Head;
        
        // لو الطالب المطلوب مسحه هو أول طالب
        if(temp->id == id)
        {
            Head = Head->next;
            delete temp;
            cout << "delete successful " << endl;
            return;
        }
        
        // البحث عن الطالب في باقي القائمة
        while (temp->next != NULL && temp->next->id != id)
        {
            temp = temp->next;
        }
        
        // لو وصلنا للآخر ومفيش حاجة
        if (temp->next == NULL)
        {
            cout << "sorry , this student is not found please be sure of id  " << endl;
            return;
        }
        
        // الحذف الآمن
        node *nodeToDelete = temp->next;
        temp->next = temp->next->next;
        delete nodeToDelete;
        cout << "delete successful " << endl;
    }

    void search(int id)
    {
         if (isempty())
        {
            cout << "this class is empty!" << endl;
            return;
        }

        node *temp = Head;

        while (temp != NULL && temp->id != id)
        {
            temp = temp->next;
        }
        
        if (temp == NULL)
        {
            cout << "sorry , this student is not found please be sure of id  " << endl;
            return;
        }

        cout << "\nsuccessful , this student is found!" << endl;
        cout << "[ Name: " << temp->name << " , GPA: " << temp->Gpa << " , ID: " << temp->id << " ]\n" << endl;
    }

    void UpdateStudent(int id, int newid, string newname, float newGpa)
    {
        if (isempty())
        {
            cout << "this class is empty!" << endl;
            return;
        }

        node *temp = Head;

        while (temp != NULL && temp->id != id)
        {
            temp = temp->next;
        }
        if (temp == NULL)
        {
            cout << "sorry , this student is not found please be sure of id  " << endl;
            return;
        }
        temp->Gpa = newGpa;
        temp->id = newid;
        temp->name = newname;
        cout << "successful , this student is updated " << endl;
    }

    // 💾 دالة حفظ البيانات في ملف إكسيل (CSV)
    void saveToFile()
    {
        ofstream file("students.csv"); 
        if (!file.is_open()) {
            cout << "Error: Cannot open file to save data!" << endl;
            return;
        }

        // كتابة العناوين في الإكسيل
        file << "ID,Name,GPA\n";

        node *temp = Head;
        while (temp != NULL)
        {
            file << temp->id << "," << temp->name << "," << temp->Gpa << "\n";
            temp = temp->next;
        }
        file.close(); 
        cout << "\n[System] All data saved to Excel (students.csv) successfully!" << endl;
    }

    // 📂 دالة قراءة البيانات من ملف الإكسيل
    void loadFromFile()
    {
        ifstream file("students.csv"); 
        if (!file.is_open()) {
            cout << "\n[System] No previous Excel data found. Starting fresh!" << endl;
            return;
        }

        string line;
        // قراءة السطر الأول وتجاهله (لأنه مجرد عناوين ID,Name,GPA)
        getline(file, line);

        cout << "\n[System] Loading data from Excel..." << endl;
        
        while (getline(file, line))
        {
            stringstream ss(line);
            string id_str, name, gpa_str;
            
            // تقسيم السطر من عند الفاصلة
            getline(ss, id_str, ',');
            getline(ss, name, ',');
            getline(ss, gpa_str, ',');

            if(!id_str.empty()) {
                int id = stoi(id_str);       // تحويل النص لرقم صحيح
                float gpa = stof(gpa_str);   // تحويل النص لرقم عشري
                insertStudent(id, name, gpa);
            }
        }
        file.close();
        cout << "[System] Data loaded successfully from Excel!" << endl;
    }
};

// 🎮 دالة main التفاعلية
int main()
{
    StudentManger school;
    
    // قراءة البيانات من الإكسيل فوراً أول ما البرنامج يفتح
    school.loadFromFile(); 

    int choice;

    while (true)
    {
        cout << "\n========== Student Management System ==========\n";
        cout << "1. Add Student\n";
        cout << "2. Display All Students\n";
        cout << "3. Search Student\n";
        cout << "4. Update Student\n";
        cout << "5. Delete Student\n";
        cout << "6. Exit & Save to Excel\n";
        cout << "===============================================\n";
        cout << "Enter your choice: ";
        cin >> choice;

        if (choice == 1)
        {
            int id;
            string name;
            float gpa;
            cout << "Enter Student ID: ";
            cin >> id;
            cout << "Enter Student Name (No spaces): ";
            cin >> name;
            cout << "Enter Student GPA: ";
            cin >> gpa;
            school.insertStudent(id, name, gpa);
        }
        else if (choice == 2)
        {
            school.display();
        }
        else if (choice == 3)
        {
            int id;
            cout << "Enter Student ID to search: ";
            cin >> id;
            school.search(id);
        }
        else if (choice == 4)
        {
            int old_id, new_id;
            string new_name;
            float new_gpa;
            cout << "Enter Old Student ID: ";
            cin >> old_id;
            cout << "Enter New Student ID: ";
            cin >> new_id;
            cout << "Enter New Student Name: ";
            cin >> new_name;
            cout << "Enter New Student GPA: ";
            cin >> new_gpa;
            school.UpdateStudent(old_id, new_id, new_name, new_gpa);
        }
        else if (choice == 5)
        {
            int id;
            cout << "Enter Student ID to delete: ";
            cin >> id;
            school.delStudent(id);
        }
        else if (choice == 6)
        {
            // الحفظ في ملف إكسيل قبل القفل
            school.saveToFile(); 
            cout << "Exiting system. Goodbye!\n";
            break; 
        }
        else
        {
            cout << "Invalid choice! Please try again.\n";
        }
    }

    return 0; 
}