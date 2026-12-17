package irvine.oeis.a338;

import irvine.oeis.UnitResistorNetworks;

/**
 * A338602 Denominators y of resistance values R=x/y that can be obtained by a network of at most 10 one-ohm resistors such that a network of more than 10 one-ohm resistors is needed to obtain the resistance y/x. Numerators are in A338601.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A338602 extends UnitResistorNetworks {

  /** Construct the sequence. */
  public A338602() {
    super(10, true, Part.DENOMINATOR);
  }
}
