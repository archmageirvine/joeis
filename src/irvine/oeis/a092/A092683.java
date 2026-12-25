package irvine.oeis.a092;

import irvine.oeis.triangle.CyclicBoundaryConvolutionTriangle;

/**
 * A092683 Triangle, read by rows, such that the convolution of each row with {1,1} produces a triangle which, when flattened, equals this flattened form of the original triangle.
 * @author Gregory Morse
 */
public class A092683 extends CyclicBoundaryConvolutionTriangle {
  /** Construct the sequence. */
  public A092683() {
    super(1, false);
  }
}
