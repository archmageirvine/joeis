package irvine.oeis.a121;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A121685 Triangle read by rows: T(n,k) is the number of binary trees having n edges and k branches (1&lt;=k&lt;=n). A binary tree is a rooted tree in which each vertex has at most two children and each child of a vertex is designated as its left or right child.
 * @author Gregory Morse
 */
public class A121685 extends BaseTriangle {
  /** Construct the sequence. */
  public A121685() {
    super(1, 1, 1);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return Functions.CATALAN.z(k / 2).multiply(Binomial.binomial(n - 1, k - 1)).shiftLeft(n - k + (k & 1));
  }
}
