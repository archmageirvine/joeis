package irvine.oeis.a339;

import irvine.oeis.OrderedPowerSums;

/**
 * A339956 Numbers that are the sum of an even square s and an odd square t such that 0 &lt; s &lt; t.
 * @author Gregory Morse
 */
public class A339956 extends OrderedPowerSums {

  /** Construct the sequence. */
  public A339956() {
    super(k -> k.multiply2().square(), k -> k.multiply2().subtract(1).square(), true);
  }
}
