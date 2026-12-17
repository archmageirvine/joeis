package irvine.oeis.a338;

import irvine.oeis.UnitResistorNetworks;

/**
 * A338598 Denominators of resistance values &lt; 1 ohm that can be obtained from a network of exactly 8 one-ohm resistors, but not from any network with fewer than 8 one-ohm resistors. Numerators are in A338580.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A338598 extends UnitResistorNetworks {

  /** Construct the sequence. */
  public A338598() {
    super(8, false, Part.DENOMINATOR);
  }
}
