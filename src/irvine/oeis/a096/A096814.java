package irvine.oeis.a096;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A096814 Row sums of triangle A096811, in which A096811(n,k) equals the k-th term of the convolution of the two prior rows indexed by (n-k) and (k-2).
 * @author Gregory Morse
 */
public class A096814 extends RowSumSequence {
  /** Construct the sequence. */
  public A096814() {
    super(0, new A096811());
  }
}
