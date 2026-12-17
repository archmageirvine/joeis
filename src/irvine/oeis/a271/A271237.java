package irvine.oeis.a271;

import irvine.oeis.SumRepresentationSequence;

/**
 * A271237 Number of ordered ways to write n as u^3 + 2*v^3 + 3*x^3 + 4*y^3 + 5*z^3, where u, v, x, y and z are nonnegative integers.
 * @author Gregory Morse
 */
public class A271237 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A271237() {
    super(0, k -> k.pow(3), k -> k.pow(3).multiply(2), k -> k.pow(3).multiply(3), k -> k.pow(3).multiply(4), k -> k.pow(3).multiply(5));
  }
}
