package irvine.oeis.a350;

import irvine.oeis.SumRepresentationSequence;

/**
 * A350088 Number of ways to write n as t^2 + w^4 + 2*x^4 + 4*y^4 + 8*z^4, where t is a positive integer, and w,x,y,z are nonnegative integers.
 * @author Gregory Morse
 */
public class A350088 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A350088() {
    super(1, k -> k.add(1).square(), k -> k.pow(4), k -> k.pow(4).multiply(2), k -> k.pow(4).multiply(4), k -> k.pow(4).multiply(8));
  }
}
