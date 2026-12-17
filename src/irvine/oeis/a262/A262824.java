package irvine.oeis.a262;

import irvine.oeis.SumRepresentationSequence;

/**
 * A262824 Number of ordered ways to write n as w^2 + x^3 + 2*y^3 + 3*z^3, where w, x, y and z are nonnegative integers.
 * @author Gregory Morse
 */
public class A262824 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A262824() {
    super(0, k -> k.square(), k -> k.pow(3), k -> k.pow(3).multiply(2), k -> k.pow(3).multiply(3));
  }
}
