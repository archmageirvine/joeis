package irvine.oeis.a117;

import irvine.oeis.triangle.ScaledToeplitzTriangle;

/**
 * A117256 Triangle T, read by rows, where matrix power T^5 has powers of 5 in the secondary diagonal: [T^5](n+1,n) = 5^(n+1), with all 1's in the main diagonal and zeros elsewhere.
 * @author Gregory Morse
 */
public class A117256 extends ScaledToeplitzTriangle {

  /** Construct the sequence. */
  public A117256() {
    super(5, 5);
  }
}
