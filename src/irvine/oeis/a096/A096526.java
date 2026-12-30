package irvine.oeis.a096;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a095.A095955;

/**
 * A096526 Initial values for f(x)=phi(sigma(x)) such that iteration of f ends in a cycle of length 4.
 * @author Gregory Morse
 */
public class A096526 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A096526() {
    super(1, 1, new A095955(), 4);
  }
}
