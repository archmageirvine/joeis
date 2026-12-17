package irvine.oeis.a273;

import irvine.oeis.SumRepresentationSequence;

/**
 * A273917 Number of ordered ways to write n as w^2 + 3*x^2 + y^4 + z^5, where w is a positive integer and x,y,z are nonnegative integers.
 * @author Gregory Morse
 */
public class A273917 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A273917() {
    super(1, k -> k.add(1).square(), k -> k.square().multiply(3), k -> k.pow(4), k -> k.pow(5));
  }
}
