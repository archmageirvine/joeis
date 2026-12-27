package irvine.oeis.a262;

import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a259.A259934;

/**
 * A262693 Characteristic function for A259934.
 * @author Gregory Morse
 */
public class A262693 extends CharacteristicFunction {

  /** Construct the sequence. */
  public A262693() {
    super(0, new A259934());
  }
}
