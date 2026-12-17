package irvine.oeis.a338;

import irvine.oeis.UnitResistorNetworks;

/**
 * A338596 Denominators of resistance values &lt; 1 ohm that can be obtained from a network of exactly 6 one-ohm resistors, but not from any network with fewer than 6 one-ohm resistors. Numerators are in A338580.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A338596 extends UnitResistorNetworks {

  /** Construct the sequence. */
  public A338596() {
    super(6, false, Part.DENOMINATOR);
  }
}
