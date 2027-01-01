package irvine.oeis.a096;

import irvine.oeis.FilterPositionSequence;

/**
 * A096991 Initial values for f(x)=sigma(phi[x])=A062402[x] such that iteration of f ends in cycle of length=4.
 * @author Gregory Morse
 */
public class A096991 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A096991() {
    super(1, 1, new A096993(), 4);
  }
}
