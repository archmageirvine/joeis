package irvine.oeis.a339;

import irvine.oeis.OrderedPowerSums;

/**
 * A339955 Numbers that are the sum of an odd square s and an even square t such that 0 &lt; s &lt; t.
 * @author Gregory Morse
 */
public class A339955 extends OrderedPowerSums {

  /** Construct the sequence. */
  public A339955() {
    super(k -> k.multiply2().subtract(1).square(), k -> k.multiply2().square(), true);
  }
}
