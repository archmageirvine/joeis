package irvine.oeis.a249;

import irvine.oeis.triangle.PowerElementaryCoefficients;

/**
 * A249677 Triangle, read by rows, with row n forming the coefficients in Product_{k=0..n} (1 + k^3*x).
 * @author Gregory Morse
 */
public class A249677 extends PowerElementaryCoefficients {
  /** Construct the sequence. */
  public A249677() {
    super(3);
  }
}
