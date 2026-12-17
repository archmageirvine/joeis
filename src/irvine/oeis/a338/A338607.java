package irvine.oeis.a338;

import irvine.oeis.UnitResistorNetworks;

/**
 * A338607 Resistance values R &lt; 1 ohm, multiplied by a common denominator 232792560 (= A338600(7)), that can be obtained from a network of exactly 7 one-ohm resistors, but not from any network with fewer than 7 one-ohm resistors.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A338607 extends UnitResistorNetworks {

  /** Construct the sequence. */
  public A338607() {
    super(7, false, Part.SCALED);
  }
}
