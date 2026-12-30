package irvine.oeis.a095;

import irvine.oeis.FilterPositionSequence;

/**
 * A095954 Initial values for f(x)=phi(sigma(x)) such that iteration of f ends in a cycle of length 6.
 * @author Gregory Morse
 */
public class A095954 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A095954() {
    super(1, 1, new A095955(), 6);
  }
}
