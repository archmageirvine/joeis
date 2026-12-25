package irvine.oeis.a121;

import irvine.oeis.triangle.FirstLeafDepthTriangle;

/**
 * A121445 Triangle read by rows: T(n,k) is the number of ternary trees with n edges and such that the first leaf in the preorder traversal is at level k (1&lt;=k&lt;=n). A ternary tree is a rooted tree in which each vertex has at most three children and each child of a vertex is designated as its left or middle or right child.
 * @author Gregory Morse
 */
public class A121445 extends FirstLeafDepthTriangle {
  /** Construct the sequence. */
  public A121445() {
    super(3);
  }
}
