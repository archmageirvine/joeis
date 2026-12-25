package irvine.oeis.a096;

import irvine.oeis.triangle.PriorRowConvolutionTriangle;

/**
 * A096811 Triangle, read by rows, such that T(n,k) equals the k-th term of the convolution of the two prior rows indexed by (n-k) and (k-2).
 * @author Gregory Morse
 */
public class A096811 extends PriorRowConvolutionTriangle {
  /** Construct the sequence. */
  public A096811() {
    super(2);
  }
}
