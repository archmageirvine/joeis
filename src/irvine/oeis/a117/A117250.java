package irvine.oeis.a117;

import irvine.oeis.triangle.ScaledToeplitzTriangle;

/**
 * A117250 Triangle T, read by rows, where matrix power T^2 has powers of 2 in the secondary diagonal: [T^2](n+1,n) = 2^(n+1), with all 1's in the main diagonal and zeros elsewhere.
 * @author Gregory Morse
 */
public class A117250 extends ScaledToeplitzTriangle {

  /** Construct the sequence. */
  public A117250() {
    super(2, 2);
  }
}
