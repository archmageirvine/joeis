package irvine.oeis.a137;

import irvine.oeis.triangle.DivisorRows;

/**
 * A137510 Irregular triangle read by rows in which row n lists the divisors of n in the range 1 &lt; d &lt; n; or 0 if there are no such divisors.
 * @author Gregory Morse
 */
public class A137510 extends DivisorRows {

  /** Construct the sequence. */
  public A137510() {
    super(1, 1, n -> interior(divisors(n), true));
  }
}
