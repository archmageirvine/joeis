package irvine.oeis.a339;

import irvine.oeis.OrderedPowerSums;

/**
 * A339997 Numbers that are the sum of an odd cube s and an even cube t such that 0 &lt; s &lt; t.
 * @author Gregory Morse
 */
public class A339997 extends OrderedPowerSums {

  /** Construct the sequence. */
  public A339997() {
    super(k -> k.multiply2().subtract(1).pow(3), k -> k.multiply2().pow(3), true);
  }
}
