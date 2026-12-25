package irvine.oeis.a091;

import irvine.oeis.triangle.PriorRowConvolutionTriangle;

/**
 * A091499 Triangle read by rows, such that T(n,k) equals the k-th term of the convolution of the two prior rows indexed by (n-k) and (k-1).
 * @author Gregory Morse
 */
public class A091499 extends PriorRowConvolutionTriangle {
  /** Construct the sequence. */
  public A091499() {
    super(1);
  }
}
