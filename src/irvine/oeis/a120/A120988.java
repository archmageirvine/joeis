package irvine.oeis.a120;

import irvine.oeis.triangle.FirstLeafDepthTriangle;

/**
 * A120988 Triangle read by rows: T(n,k) is the number of binary trees with n edges and such that the first leaf in the preorder traversal is at level k (1&lt;=k&lt;=n). A binary tree is a rooted tree in which each vertex has at most two children and each child of a vertex is designated as its left or right child.
 * @author Gregory Morse
 */
public class A120988 extends FirstLeafDepthTriangle {
  /** Construct the sequence. */
  public A120988() {
    super(2);
  }
}
