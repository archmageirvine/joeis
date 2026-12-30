package irvine.oeis.a095;

import irvine.oeis.FilterPositionSequence;

/**
 * A095952 Initial values for f(x)=phi(sigma(x)) such that iteration of f ends in cycle of length=1.
 * @author Gregory Morse
 */
public class A095952 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A095952() {
    super(1, 1, new A095955(), 1);
  }
}
