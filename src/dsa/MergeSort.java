package dsa;

import models.Shipment;

public class MergeSort {

    public void sort(Shipment[] shipments, int left, int right) {

        if (left < right) {

            int mid = (left + right) / 2;

            sort(shipments, left, mid);
            sort(shipments, mid + 1, right);

            merge(shipments, left, mid, right);
        }
    }

    private void merge(Shipment[] shipments, int left, int mid, int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        Shipment[] L = new Shipment[n1];
        Shipment[] R = new Shipment[n2];

        for (int i = 0; i < n1; i++)
            L[i] = shipments[left + i];

        for (int j = 0; j < n2; j++)
            R[j] = shipments[mid + 1 + j];

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {

            if (L[i].getShipmentId() <= R[j].getShipmentId()) {
                shipments[k++] = L[i++];
            } else {
                shipments[k++] = R[j++];
            }
        }

        while (i < n1)
            shipments[k++] = L[i++];

        while (j < n2)
            shipments[k++] = R[j++];
    }
}