package irvine.oeis.a103;

import irvine.oeis.triangle.SortedRowConvolution;

/**
 * A103286 Triangle, read by rows, where row n+1 is formed by sorting, in ascending order, the result of the convolution of row n with {2,1}.
 * @author Gregory Morse
 */
public class A103286 extends SortedRowConvolution {
  /** Construct the sequence. */
  public A103286() {
    super(2, 1);
  }
}
