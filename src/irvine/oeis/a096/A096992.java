package irvine.oeis.a096;

import irvine.oeis.FilterPositionSequence;

/**
 * A096992 Initial values for f(x)=sigma(phi[x])=A062402[x] such that iteration of f ends in cycle of length=6.
 * @author Gregory Morse
 */
public class A096992 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A096992() {
    super(1, 1, new A096993(), 6);
  }
}
