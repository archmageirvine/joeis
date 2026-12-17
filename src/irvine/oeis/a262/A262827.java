package irvine.oeis.a262;

import irvine.oeis.SumRepresentationSequence;

/**
 * A262827 Number of ordered ways to write n as w^2 + x^3 + y^4 + 2*z^4, where w, x, y and z are nonnegative integers.
 * @author Gregory Morse
 */
public class A262827 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A262827() {
    super(0, k -> k.square(), k -> k.pow(3), k -> k.pow(4), k -> k.pow(4).multiply(2));
  }
}
