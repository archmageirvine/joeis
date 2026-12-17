package irvine.oeis.a338;

import irvine.oeis.UnitResistorNetworks;

/**
 * A338587 Numerators of resistance values &lt; 1 ohm that can be obtained from a network of exactly 7 one-ohm resistors, but not from any network with fewer than 7 one-ohm resistors. Denominators are in A338597.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A338587 extends UnitResistorNetworks {

  /** Construct the sequence. */
  public A338587() {
    super(7, false, Part.NUMERATOR);
  }
}
