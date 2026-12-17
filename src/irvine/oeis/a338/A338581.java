package irvine.oeis.a338;

import irvine.oeis.UnitResistorNetworks;

/**
 * A338581 Numerators x of resistance values R=x/y that can be obtained by a network of at most 11 one-ohm resistors such that a network of more than 11 one-ohm resistors is needed to obtain the resistance y/x. Denominators are in A338591.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A338581 extends UnitResistorNetworks {

  /** Construct the sequence. */
  public A338581() {
    super(11, true, Part.NUMERATOR);
  }
}
