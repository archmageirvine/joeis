package irvine.oeis.a340;

import irvine.oeis.OrderedPowerSums;

/**
 * A340050 Numbers that are the sum of a cube s and a fourth power t such that 0 &lt; s &lt; t.
 * @author Gregory Morse
 */
public class A340050 extends OrderedPowerSums {

  /** Construct the sequence. */
  public A340050() {
    super(k -> k.pow(3), k -> k.pow(4), true);
  }
}
