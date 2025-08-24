#include <stdio.h>
#include <unistd.h>
#include <sys/wait.h>

int main() {
    int parent_pid, child1_pid, child2_pid, grandchild1_pid, grandchild2_pid;

    parent_pid = fork();                                // Create a child process

    switch (parent_pid) {
        case -1:
            perror("fork error");                       // fork failed
            break;
        case 0:
            child1_pid = fork();                        // Create a child process
            child2_pid = fork();                       // Create a child process

            switch (child1_pid) {
                case -1:
                    perror("fork error");
                    break;
                case 0:
                    printf("I am grandchild1 process and my PID is %d\n. My parent child1 has PID %d\n. My grandparent G has PID  %d\n", getpid(), getppid(), parent_pid);
                    break;
                default:
                    wait(&child1_pid);
                    break;
            }

            switch (child2_pid) {
                case -1:
                    perror("fork error");             // fork failed
                    break;
                case 0:
                    printf("I am grandchild2 process and my PID is %d\n. My parent child2 has PID %d\n. My grandparent G has PID  %d\n", getpid(), getppid(), parent_pid);
                    break;
                default:
                    wait(&child2_pid);
                    break;
            }
        default:
            wait(&grandchild2_pid);                 // suspend grandchild
            wait(&grandchild1_pid);                 // suspend grandchild
            break;
    }
} // end of main
