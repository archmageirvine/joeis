package irvine.oeis.a276;

import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a273.A273670;

/**
 * A276950 Characteristic function for A273670: 1 if there is at least one maximal digit present in the factorial representation of n (A007623), otherwise 0.
 * @author Gregory Morse
 */
public class A276950 extends CharacteristicFunction {

  /** Construct the sequence. */
  public A276950() {
    super(0, new A273670());
  }
}
