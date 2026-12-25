package irvine.oeis.a117;

import irvine.oeis.triangle.ScaledToeplitzTriangle;

/**
 * A117262 Triangle T, read by rows, where matrix inverse T^-1 has -3^n in the secondary diagonal: [T^-1](n+1,n) = -3^n, with all 1's in the main diagonal and zeros elsewhere.
 * @author Gregory Morse
 */
public class A117262 extends ScaledToeplitzTriangle {

  /** Construct the sequence. */
  public A117262() {
    super(0, 3);
  }
}
