package irvine.oeis.a095;

import irvine.oeis.FilterPositionSequence;

/**
 * A095953 Initial values for f(x) = phi(sigma(x)) such that iteration of f ends in a cycle of length 3.
 * @author Gregory Morse
 */
public class A095953 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A095953() {
    super(1, 1, new A095955(), 3);
  }
}
