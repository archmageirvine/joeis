package irvine.oeis.a093;

import irvine.oeis.triangle.WeightedRowConvolutionTriangle;

/**
 * A093010 Triangle, read by rows, such that the convolution of the n-th row with the natural numbers forms the n-th diagonal, for n&gt;=0, where each row begins with 1.
 * @author Gregory Morse
 */
public class A093010 extends WeightedRowConvolutionTriangle {
  /** Construct the sequence. */
  public A093010() {
    super(false);
  }
}
