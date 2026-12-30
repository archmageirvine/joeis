package irvine.oeis.a213;

import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a179.A179016;

/**
 * A213719 Characteristic function for A179016.
 * @author Gregory Morse
 */
public class A213719 extends CharacteristicFunction {

  /** Construct the sequence. */
  public A213719() {
    super(0, new A179016());
  }
}
