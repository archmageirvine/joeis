package irvine.oeis.a102;

import irvine.oeis.triangle.CompositionalConvolutionTriangle;

/**
 * A102230 Triangle, read by rows, where each column equals the convolution of A032349 with the prior column, starting with column 0 equal to A032349 shift right.
 * @author Gregory Morse
 */
public class A102230 extends CompositionalConvolutionTriangle {
  /** Construct the sequence. */
  public A102230() {
    super(true);
  }
}
