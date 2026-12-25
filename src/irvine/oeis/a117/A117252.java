package irvine.oeis.a117;

import irvine.oeis.triangle.ScaledToeplitzTriangle;

/**
 * A117252 Triangle T, read by rows, where matrix power T^3 has powers of 3 in the secondary diagonal: [T^3](n+1,n) = 3^(n+1), with all 1's in the main diagonal and zeros elsewhere.
 * @author Gregory Morse
 */
public class A117252 extends ScaledToeplitzTriangle {

  /** Construct the sequence. */
  public A117252() {
    super(3, 3);
  }
}
