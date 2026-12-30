package irvine.oeis.a096;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a095.A095955;

/**
 * A096888 Initial values for f(x)=phi(sigma(x)) such that iteration of f ends in cycle of length=11.
 * @author Gregory Morse
 */
public class A096888 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A096888() {
    super(1, 1, new A095955(), 11);
  }
}
