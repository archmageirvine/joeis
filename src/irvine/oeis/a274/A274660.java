package irvine.oeis.a274;

import irvine.oeis.triangle.DivisorRows;

/**
 * A274660 Irregular triangle read by rows in which row n lists the divisors d of 2*n+1 (A274658), given the sign (-1)^(n + (d-1)/2).
 * @author Gregory Morse
 */
public class A274660 extends DivisorRows {

  /** Construct the sequence. */
  public A274660() {
    super(0, 0, DivisorRows::signedOddRows);
  }
}
