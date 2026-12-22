package irvine.oeis.a215;

import irvine.math.z.Z;
import irvine.oeis.tree.ExponentiationTrees;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A215703 A(n,k) is the n-th derivative of f_k at x=1, and f_k is the k-th of all functions that are representable as x^x^...^x with m&gt;=1 x's and parentheses inserted in all possible ways; square array A(n,k), n&gt;=0, k&gt;=1, read by antidiagonals.
 * @author Gregory Morse
 */
public class A215703 extends UpperLeftTriangle {

  private final ExponentiationTrees mTrees = new ExponentiationTrees();

  @Override
  public Z matrixElement(final int n, final int k) {
    return mTrees.derivative(n, k);
  }

  /** Construct the sequence. */
  public A215703() {
    super(0, 0, 1, -1);
  }
}
