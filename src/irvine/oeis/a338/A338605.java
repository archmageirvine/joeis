package irvine.oeis.a338;

import irvine.oeis.UnitResistorNetworks;

/**
 * A338605 Resistance values R &lt; 1 ohm, multiplied by their common denominator 840 (= A338600(5)), that can be obtained from a network of exactly 5 one-ohm resistors, but not from any network with fewer than 5 one-ohm resistors.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A338605 extends UnitResistorNetworks {

  /** Construct the sequence. */
  public A338605() {
    super(5, false, Part.SCALED);
  }
}
