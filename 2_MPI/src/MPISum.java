import mpi.*;

public class MPISum {

    public static void main(String[] args) throws Exception {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        int root = 0;

        int[] sendBuffer = new int[size];
        int[] recvBuffer = new int[1];

        // Root process creates array
        if (rank == root) {

            System.out.println("Root process created array:");

            for (int i = 0; i < size; i++) {
                sendBuffer[i] = i + 1;
                System.out.print(sendBuffer[i] + " ");
            }

            System.out.println();
        }

        // Scatter values to all processes
        MPI.COMM_WORLD.Scatter(
                sendBuffer,
                0,
                1,
                MPI.INT,
                recvBuffer,
                0,
                1,
                MPI.INT,
                root);

        // Local computation
        int localSum = recvBuffer[0];

        System.out.println(
                "Process " + rank +
                " received " + recvBuffer[0] +
                " and intermediate sum is " +
                localSum);

        int[] localBuffer = { localSum };
        int[] finalResult = new int[1];

        // Reduce using SUM
        MPI.COMM_WORLD.Reduce(
                localBuffer,
                0,
                finalResult,
                0,
                1,
                MPI.INT,
                MPI.SUM,
                root);

        // Root prints final result
        if (rank == root) {

            System.out.println(
                    "Final sum at root process: "
                    + finalResult[0]);
        }

        MPI.Finalize();
    }
}