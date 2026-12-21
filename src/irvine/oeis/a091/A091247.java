package irvine.oeis.a091;

import irvine.oeis.CharacteristicFunction;

/**
 * A091247 Characteristic function of A091242: 1 if the n-th GF(2)[X] polynomial is reducible, 0 otherwise.
 * @author Gregory Morse
 */
public class A091247 extends CharacteristicFunction {

  /** Construct the sequence. */
  public A091247() {
    super(0, new A091242());
  }
}
