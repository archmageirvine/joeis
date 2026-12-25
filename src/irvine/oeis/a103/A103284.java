package irvine.oeis.a103;

import irvine.oeis.triangle.SortedRowConvolution;

/**
 * A103284 Triangle, read by rows, where row n+1 is formed by sorting, in ascending order, the result of the convolution of row n with {1,1}.
 * @author Gregory Morse
 */
public class A103284 extends SortedRowConvolution {
  /** Construct the sequence. */
  public A103284() {
    super(1, 1);
  }
}
