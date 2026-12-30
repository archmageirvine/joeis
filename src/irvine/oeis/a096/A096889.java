package irvine.oeis.a096;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a095.A095955;

/**
 * A096889 Initial values for f(x)=phi(sigma(x)) such that iteration of f ends in cycle of length=15.
 * @author Gregory Morse
 */
public class A096889 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A096889() {
    super(1, 1, new A095955(), 15);
  }
}
