package irvine.oeis.a096;

import irvine.oeis.triangle.PriorRowConvolutionTriangle;

/**
 * A096815 Triangle, read by rows, such that T(n,k) equals the k-th term of the convolution of the two prior rows indexed by (n-k) and k.
 * @author Gregory Morse
 */
public class A096815 extends PriorRowConvolutionTriangle {
  /** Construct the sequence. */
  public A096815() {
    super(0);
  }
}
