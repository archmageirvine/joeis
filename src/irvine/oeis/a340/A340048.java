package irvine.oeis.a340;

import irvine.oeis.OrderedPowerSums;

/**
 * A340048 Numbers that are the sum of a cube s and a fourth power t such that 0 &lt; s &lt;= t.
 * @author Gregory Morse
 */
public class A340048 extends OrderedPowerSums {

  /** Construct the sequence. */
  public A340048() {
    super(k -> k.pow(3), k -> k.pow(4), false);
  }
}
