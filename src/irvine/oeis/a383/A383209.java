package irvine.oeis.a383;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A383209 Irregular triangle read by rows in which row n lists the odd divisors m of n such that there is a divisor d of n with d &lt; m &lt; 2*d, or 0 if such odd divisors do not exist.
 * @author Gregory Morse
 */
public class A383209 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A383209() {
    super(1, 1, n -> adjacentRatio(n, 3));
  }
}
