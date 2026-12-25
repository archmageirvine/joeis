package irvine.oeis.a092;

import irvine.oeis.triangle.WeightedRowConvolutionTriangle;

/**
 * A092422 Triangle, read by rows, where T(n,k) equals the k-th term of the convolution of the (n-k)-th row with the (2k)-th Fibonacci polynomial (A011973).
 * @author Gregory Morse
 */
public class A092422 extends WeightedRowConvolutionTriangle {
  /** Construct the sequence. */
  public A092422() {
    super(true);
  }
}
