package irvine.oeis.a117;

import irvine.oeis.triangle.ScaledToeplitzTriangle;

/**
 * A117254 Triangle T, read by rows, where matrix power T^4 has powers of 4 in the secondary diagonal: [T^4](n+1,n) = 4^(n+1), with all 1's in the main diagonal and zeros elsewhere.
 * @author Gregory Morse
 */
public class A117254 extends ScaledToeplitzTriangle {

  /** Construct the sequence. */
  public A117254() {
    super(4, 4);
  }
}
