package irvine.oeis.a346;

import irvine.oeis.SumRepresentationSequence;

/**
 * A346643 Number of ways to write n as w^2 + 2*x^2 + 3*y^4 + 4*z^4, where w,x,y,z are nonnegative integers.
 * @author Gregory Morse
 */
public class A346643 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A346643() {
    super(0, k -> k.square(), k -> k.square().multiply(2), k -> k.pow(4).multiply(3), k -> k.pow(4).multiply(4));
  }
}
