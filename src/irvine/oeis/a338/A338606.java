package irvine.oeis.a338;

import irvine.oeis.UnitResistorNetworks;

/**
 * A338606 Resistance values R &lt; 1 ohm, multiplied by a common denominator 360360 (= A338600(6)), that can be obtained from a network of exactly 6 one-ohm resistors, but not from any network with fewer than 6 one-ohm resistors.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A338606 extends UnitResistorNetworks {

  /** Construct the sequence. */
  public A338606() {
    super(6, false, Part.SCALED);
  }
}
