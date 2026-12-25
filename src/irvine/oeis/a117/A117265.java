package irvine.oeis.a117;

import irvine.oeis.triangle.ScaledToeplitzTriangle;

/**
 * A117265 Triangle T, read by rows, where matrix power T^-2 has -2^(n+1) in the secondary diagonal: [T^-2](n+1,n) = -2^(n+1), with all 1's in the main diagonal and zeros elsewhere.
 * @author Gregory Morse
 */
public class A117265 extends ScaledToeplitzTriangle {

  /** Construct the sequence. */
  public A117265() {
    super(-2, 2);
  }
}
