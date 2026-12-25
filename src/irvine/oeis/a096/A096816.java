package irvine.oeis.a096;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A096816 Row sums of triangle A096815, in which A096815(n,k) equals the k-th term of the convolution of the two prior rows indexed by (n-k) and k.
 * @author Gregory Morse
 */
public class A096816 extends RowSumSequence {
  /** Construct the sequence. */
  public A096816() {
    super(0, new A096815());
  }
}
