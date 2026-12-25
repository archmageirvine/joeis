package irvine.oeis.a118;

import irvine.oeis.triangle.CubicSeriesConvolutionTriangle;

/**
 * A118343 Triangle, read by rows, where diagonals are successive self-convolutions of A108447.
 * @author Gregory Morse
 */
public class A118343 extends CubicSeriesConvolutionTriangle {
  /** Construct the sequence. */
  public A118343() {
    super(1);
  }
}
