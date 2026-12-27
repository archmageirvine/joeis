package irvine.oeis.a379;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A379461 Irregular triangle read by rows in which row n lists the divisors m of n such that there is a divisor d of n with d &lt; m &lt; 2*d, or 0 if such divisors do not exist.
 * @author Gregory Morse
 */
public class A379461 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A379461() {
    super(1, 1, n -> adjacentRatio(n, 2));
  }
}
