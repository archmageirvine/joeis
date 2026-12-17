package irvine.oeis.a347;

import irvine.oeis.SumRepresentationSequence;

/**
 * A347865 Number of ways to write n as w^2 + 2*x^2 + y^4 + 3*z^4, where w,x,y,z are nonnegative integers.
 * @author Gregory Morse
 */
public class A347865 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A347865() {
    super(0, k -> k.square(), k -> k.square().multiply(2), k -> k.pow(4), k -> k.pow(4).multiply(3));
  }
}
