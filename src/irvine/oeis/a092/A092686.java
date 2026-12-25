package irvine.oeis.a092;

import irvine.oeis.triangle.CyclicBoundaryConvolutionTriangle;

/**
 * A092686 Triangle, read by rows, such that the convolution of each row with {1,2} produces a triangle which, when flattened, equals this flattened form of the original triangle.
 * @author Gregory Morse
 */
public class A092686 extends CyclicBoundaryConvolutionTriangle {
  /** Construct the sequence. */
  public A092686() {
    super(2, false);
  }
}
