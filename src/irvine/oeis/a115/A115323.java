package irvine.oeis.a115;

import irvine.oeis.triangle.SortedRowConvolution;

/**
 * A115323 Triangle, read by rows, where row n+1 is formed by sorting, in ascending order, the result of the convolution of row n (consisting of 2n+1 terms) with [1,1,1].
 * @author Gregory Morse
 */
public class A115323 extends SortedRowConvolution {
  /** Construct the sequence. */
  public A115323() {
    super(1, 1, 1);
  }
}
