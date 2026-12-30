package irvine.oeis.a091;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A091501 Row sums of triangle A091499, in which A091499(n,k) equals the k-th term of the convolution of the two prior rows indexed by (n-k) and (k-1).
 * @author Gregory Morse
 */
public class A091501 extends RowSumSequence {

  /** Construct the sequence. */
  public A091501() {
    super(0, new A091499());
  }
}
