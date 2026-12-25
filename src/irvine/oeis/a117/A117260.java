package irvine.oeis.a117;

import irvine.oeis.triangle.ScaledToeplitzTriangle;

/**
 * A117260 Triangle T, read by rows, where matrix inverse T^-1 has -2^n in the secondary diagonal: [T^-1](n+1,n) = -2^n, with all 1's in the main diagonal and zeros elsewhere.
 * @author Gregory Morse
 */
public class A117260 extends ScaledToeplitzTriangle {

  /** Construct the sequence. */
  public A117260() {
    super(0, 2);
  }
}
