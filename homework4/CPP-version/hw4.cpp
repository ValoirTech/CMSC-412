#include <iostream>
#define MAX 10                                              // maximum size of array
using namespace std;

/**
 * Homework4
 *
 * @author Telfort
 *
 * @created 8 Sep 2025
 *
 * @summary This program is based on
 * the example provided on
 * https://www.hackerearth.com/blog/dijkstras-bankers-algorithm-detailed-explaination.
 * The banker algorithm will check whether
 * resources can be allocated to a process then
 * determine whether it is a safe sequence.
 */

/**
 * TODO: Need update method
 * Update methods to catch negative number
 * when calculating the NEED for a process
 * otherwise the result won't be accurate.
 */

class homework4 {
    private:
        int al[MAX][MAX],m[MAX][MAX],n[MAX][MAX],avail[MAX];
        int processQuantity,resourceQuantity,k,result[MAX],processID,work[MAX],finish[MAX];

    public:
        homework4();
        void getUserInput();
        void calculateNeed();
        int search(int) const;
        void getResult() const;
};

homework4::homework4() {
    k=0;
    for(int i = 0; i < MAX; i++) {
        for(int j = 0; j < MAX; j++) {
            al[i][j] = 0;
            m[i][j] = 0;
            n[i][j] = 0;
        }
        avail[i] = 0;
        result[i] = 0;
        finish[i] = 0;
    }
}

/**
* The method outlined below will prompt the user to input the following data:
* The number of processes the user intends to allocate.
* The resources the user intends to allocate, with each resource being entered one at a time.
* The available resources, with each resource being entered one at a time.
 */
void homework4::getUserInput() {
    int i,j;
    cout << "Enter the number of processes:";
    cin >> processQuantity;
    cout << "Enter the number of resources:";
    cin >> resourceQuantity;
    cout << "Enter the allocated resources for each process: " << endl;
    for(i = 0; i < processQuantity; i++) {
        cout<<"\nProcess "<<i;
        for(j = 0; j < resourceQuantity; j++) {
            cout<<"\nResource "<<j<<":";
            cin>>al[i][j];
        }
    }
    cout<<"Enter the maximum resources that are needed for each process: "<<endl;
    for(i=0; i < processQuantity; i++) {
        cout<<"\nProcess "<<i;
        for(j = 0; j < resourceQuantity; j++) {
            cout<<"\nResource "<<j<<":";
            cin>>m[i][j];
            n[i][j] = m[i][j] - al[i][j];
        }
    }
    cout << "Enter the currently available resources in the system: ";
    for(j=0; j < resourceQuantity; j++) {
        cout<<"Resource "<<j<<":";
        cin>>avail[j];
        work[j] = -1;
    }
    for(i=0; i <processQuantity; i++) {
        finish[i] = 0;
    }
}

/**
 * The method below will
 * compute the need for each
 * process based on the data
 * provided by the user.
 */
void homework4::calculateNeed() {
    int i= 0, j;
    while(true) {
        if(finish[i] == 0)
        {
            processID = search(i);
            if(processID != -1) {
                result[k++] = i;
                finish[i] = 1;
                for(j=0;j<resourceQuantity;j++) {
                    avail[j] = avail[j]+al[i][j];
                }
            }
        }
        i++;
        if(i == processQuantity) {
            int flag = 0;
            for(j = 0; j < resourceQuantity; j++) {
                if(avail[j] != work[j]) {
                    flag = 1;
                }
            }
            for(j = 0; j < resourceQuantity; j++) {
                work[j] = avail[j];
            }

            if(flag == 0) {
                break;
            } else {
                i = 0;
            }
        }
    }
}

int homework4::search(int i) const {
    for(int j = 0;j < resourceQuantity; j++) {
        if(n[i][j] > avail[j])
            return -1;
    }
    return 0;
}

/**
 * The method below
 * will display the result once
 * the system is done with the calculation.
 * Furthermore, it will display the
 * safe and unsafe sequence for each process.
 */
void homework4::getResult() const {
    int i,j;
    cout<<endl<<"OUTPUT:";
    cout<<endl<<"========";
    cout<<endl<<"PROCESS\t     ALLOCATED\t     MAXIMUM\t\t     NEED";
    for(i = 0; i < processQuantity; i++) {
        cout<<"\nP"<<i<<"\t\t     ";
        for(j = 0; j < resourceQuantity; j++) {
            cout<<al[i][j]<<"  ";
        }
        cout<<"\t\t   ";
        for (j = 0 ; j < resourceQuantity; j++) {
            cout<<m[i][j]<<"  ";
        }
        cout<<"\t\t   ";
        for(j = 0; j < resourceQuantity; j++ ) {
            cout<<n[i][j]<<"  ";
        }
    }
    cout<<"\nThe sequence of the safe processes are: \n";
    for(i = 0; i < k; i++) {
        int temp = result[i] ;
        cout<<"P"<<temp<<" ";
    }
    cout<<"\nThe sequence of unsafe processes are: \n";
    int flg = 0;
    for (i = 0; i < processQuantity; i++) {
        if(finish[i]==0)
        {
        flg = 1;
        }
        cout<<"P"<<i<<" ";
    }
    cout<<endl<<"RESULT:";
    cout<<endl<<"=======";
    if(flg == 1) {
        cout<<endl<<"The system is not in safe state and deadlock may occur!!";
    } else {
        cout<<endl<<"The system is in safe state and deadlock will not occur!!";
    }
}

int main() {
    cout<<" DEADLOCK BANKER’S ALGORITHM "<<endl;
    homework4 banker_algorithm;
    banker_algorithm.getUserInput();
    banker_algorithm.calculateNeed();
    banker_algorithm.getResult();
}