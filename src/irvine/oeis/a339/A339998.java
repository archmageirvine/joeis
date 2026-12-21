package irvine.oeis.a339;

import irvine.oeis.OrderedPowerSums;

/**
 * A339998 Numbers that are the sum of an even cube s and an odd cube t such that 0 &lt; s &lt; t.
 * @author Gregory Morse
 */
public class A339998 extends OrderedPowerSums {

  /** Construct the sequence. */
  public A339998() {
    super(k -> k.multiply2().pow(3), k -> k.multiply2().subtract(1).pow(3), true);
  }
}
