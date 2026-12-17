package irvine.oeis.a338;

import irvine.oeis.UnitResistorNetworks;

/**
 * A338601 Numerators x of resistance values R=x/y that can be obtained by a network of at most 10 one-ohm resistors such that a network of more than 10 one-ohm resistors is needed to obtain the resistance y/x. Denominators are in A338602.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A338601 extends UnitResistorNetworks {

  /** Construct the sequence. */
  public A338601() {
    super(10, true, Part.NUMERATOR);
  }
}
