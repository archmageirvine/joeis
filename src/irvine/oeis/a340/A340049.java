package irvine.oeis.a340;

import irvine.oeis.OrderedPowerSums;

/**
 * A340049 Numbers that are the sum of a fourth power s and a cube t such that 0 &lt; s &lt;= t.
 * @author Gregory Morse
 */
public class A340049 extends OrderedPowerSums {

  /** Construct the sequence. */
  public A340049() {
    super(k -> k.pow(4), k -> k.pow(3), false);
  }
}
