package irvine.oeis.a118;

import irvine.oeis.triangle.CubicSeriesConvolutionTriangle;

/**
 * A118354 Convolution triangle, read by rows, where diagonals are successive self-convolutions of A118351.
 * @author Gregory Morse
 */
public class A118354 extends CubicSeriesConvolutionTriangle {
  /** Construct the sequence. */
  public A118354() {
    super(3);
  }
}
