package irvine.oeis.a246;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A246385 Row sums of triangular matrix A246381 = exp(L) where L(n,k) = C(2*n, 2*k+1)/2.
 * @author Gregory Morse
 */
public class A246385 extends RowSumSequence {

  /** Construct the sequence. */
  public A246385() {
    super(0, new A246381());
  }
}
