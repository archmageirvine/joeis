package irvine.oeis.a096;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a095.A095955;

/**
 * A096890 Initial values for f(x)=phi(sigma(x)) such that iteration of f ends in a cycle of length 18.
 * @author Gregory Morse
 */
public class A096890 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A096890() {
    super(1, 1, new A095955(), 18);
  }
}
