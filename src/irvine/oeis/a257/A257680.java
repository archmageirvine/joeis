package irvine.oeis.a257;

import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a256.A256450;

/**
 * A257680 Characteristic function for A256450: 1 if there is at least one 1-digit present in the factorial representation of n (A007623), otherwise 0.
 * @author Gregory Morse
 */
public class A257680 extends CharacteristicFunction {

  /** Construct the sequence. */
  public A257680() {
    super(0, new A256450());
  }
}
