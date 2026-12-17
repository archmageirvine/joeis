package irvine.oeis.a262;

import irvine.oeis.SumRepresentationSequence;

/**
 * A262857 Number of ordered ways to write n as w^3 + 2*x^3 + y^2 + 2*z^2, where w, x, y and z are nonnegative integers.
 * @author Gregory Morse
 */
public class A262857 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A262857() {
    super(0, k -> k.pow(3), k -> k.pow(3).multiply(2), k -> k.square(), k -> k.square().multiply(2));
  }
}
