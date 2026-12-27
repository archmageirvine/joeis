package irvine.oeis.a379;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A379288 Irregular triangle read by rows in which row n lists the odd divisors of n excluding odd divisors e for which there exists another divisor j with j &lt; e &lt; 2*j.
 * @author Gregory Morse
 */
public class A379288 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A379288() {
    super(1, 1, n -> adjacentRatio(n, 0));
  }
}
