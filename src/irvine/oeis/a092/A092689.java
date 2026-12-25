package irvine.oeis.a092;

import irvine.oeis.triangle.CyclicBoundaryConvolutionTriangle;

/**
 * A092689 Triangle, read by rows, such that the convolution of each row with {1,2} produces a triangle which, after the main diagonal is divided by 2 and the triangle is flattened, equals this flattened form of the original triangle.
 * @author Gregory Morse
 */
public class A092689 extends CyclicBoundaryConvolutionTriangle {
  /** Construct the sequence. */
  public A092689() {
    super(2, true);
  }
}
