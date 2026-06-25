package dsa;

import models.Shipment;

public class AVLTree {
    class Node {
        Shipment shipment;
        int height;
        Node left, right;

        Node(Shipment shipment) {
            this.shipment = shipment;
            height = 1;
        }
    }

    private Node root;

    private int height(Node node) {
        return (node == null) ? 0 : node.height;
    }

    private int getBalance(Node node) {
        return (node == null) ? 0 : height(node.left) - height(node.right);
    }

    private Node rightRotate(Node y) {
        Node x = y.left;
        Node t2 = x.right;
        x.right = y;
        y.left = t2;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        return x;
    }

    private Node leftRotate(Node x) {
        Node y = x.right;
        Node t2 = y.left;
        y.left = x;
        x.right = t2;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        return y;
    }

    public void insert(Shipment shipment) {
        root = insert(root, shipment);
    }

    private Node insert(Node node, Shipment shipment) {
        if (node == null) {
            return new Node(shipment);
        }
        if (shipment.getShipmentId() < node.shipment.getShipmentId()) {
            node.left = insert(node.left, shipment);
        } else if (shipment.getShipmentId() > node.shipment.getShipmentId()) {
            node.right = insert(node.right, shipment);
        } else {
            return node;
        }
        node.height = 1 + Math.max(height(node.left), height(node.right));
        int balance = getBalance(node);
        if (balance > 1 && shipment.getShipmentId() < node.left.shipment.getShipmentId()) {
            return rightRotate(node);
        }
        if (balance < -1 && shipment.getShipmentId() > node.right.shipment.getShipmentId()) {
            return leftRotate(node);
        }
        if (balance > 1 && shipment.getShipmentId() > node.left.shipment.getShipmentId()) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        if (balance < -1 && shipment.getShipmentId() < node.right.shipment.getShipmentId()) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }
        return node;
    }

    public Shipment search(int shipmentId) {
        Node current = root;
        while (current != null) {
            if (shipmentId == current.shipment.getShipmentId()) {
                return current.shipment;
            }
            if (shipmentId < current.shipment.getShipmentId()) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return null;
    }

    public void display() {
        if (root == null) {
            System.out.println("\nNo Shipments Found.");
            return;
        }
        System.out.println("\n=======================================================================================================");
        System.out.println("| Shipment ID | Customer Name   | Product Name    | Quantity | Route                          | Status     |");
        System.out.println("=======================================================================================================");
        inorder(root);
        System.out.println("=======================================================================================================");
    }

    private void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            node.shipment.printRow();
            inorder(node.right);
        }
    }

    public void delete(int shipmentId) {
        root = delete(root, shipmentId);
    }

    private Node delete(Node node, int shipmentId) {
        if (node == null) {
            return null;
        }
        if (shipmentId < node.shipment.getShipmentId()) {
            node.left = delete(node.left, shipmentId);
        } else if (shipmentId > node.shipment.getShipmentId()) {
            node.right = delete(node.right, shipmentId);
        } else {
            if ((node.left == null) || (node.right == null)) {
                Node temp = (node.left != null) ? node.left : node.right;
                if (temp == null) {
                    node = null;
                } else {
                    node = temp;
                }
            } else {
                Node temp = minValueNode(node.right);
                node.shipment = temp.shipment;
                node.right = delete(node.right, temp.shipment.getShipmentId());
            }
        }
        if (node == null) {
            return null;
        }
        node.height = Math.max(height(node.left), height(node.right)) + 1;
        int balance = getBalance(node);
        if (balance > 1 && getBalance(node.left) >= 0) {
            return rightRotate(node);
        }
        if (balance > 1 && getBalance(node.left) < 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        if (balance < -1 && getBalance(node.right) <= 0) {
            return leftRotate(node);
        }
        if (balance < -1 && getBalance(node.right) > 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }
        return node;
    }

    private Node minValueNode(Node node) {
        Node current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }
}