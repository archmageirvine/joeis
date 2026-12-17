package irvine.oeis.a338;

import irvine.oeis.UnitResistorNetworks;

/**
 * A338591 Denominators y of resistance values R=x/y that can be obtained by a network of at most 11 one-ohm resistors such that a network of more than 11 one-ohm resistors is needed to obtain the resistance y/x. Numerators are in A338581.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A338591 extends UnitResistorNetworks {

  /** Construct the sequence. */
  public A338591() {
    super(11, true, Part.DENOMINATOR);
  }
}
