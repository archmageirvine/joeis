package irvine.oeis.a272;

import irvine.oeis.SumRepresentationSequence;

/**
 * A272979 Number of ways to write n as x^2 + 2*y^2 + 3*z^3 + 4*w^4 with x,y,z,w nonnegative integers.
 * @author Gregory Morse
 */
public class A272979 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A272979() {
    super(0, k -> k.square(), k -> k.square().multiply(2), k -> k.pow(3).multiply(3), k -> k.pow(4).multiply(4));
  }
}
