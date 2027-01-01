package irvine.oeis.a096;

import irvine.oeis.FilterPositionSequence;

/**
 * A096989 Initial values for f(x)=sigma(phi[x])=A062402[x] such that iteration of f ends in cycle of length=2.
 * @author Gregory Morse
 */
public class A096989 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A096989() {
    super(1, 1, new A096993(), 2);
  }
}
