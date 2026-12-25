package irvine.oeis.a117;

import irvine.oeis.triangle.ScaledToeplitzTriangle;

/**
 * A117258 Triangle T, read by rows, where matrix power T^2 has 2*4^n in the secondary diagonal: [T^2](n+1,n) = 2*4^n, with all 1's in the main diagonal and zeros elsewhere.
 * @author Gregory Morse
 */
public class A117258 extends ScaledToeplitzTriangle {

  /** Construct the sequence. */
  public A117258() {
    super(2, 4);
  }
}
