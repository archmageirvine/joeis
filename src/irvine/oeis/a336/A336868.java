package irvine.oeis.a336;

import irvine.oeis.CharacteristicFunction;

/**
 * A336868 Indicator function for numbers k such that k! has distinct prime multiplicities.
 * @author Gregory Morse
 */
public class A336868 extends CharacteristicFunction {

  /** Construct the sequence. */
  public A336868() {
    super(0, new A336867(), false);
  }
}
