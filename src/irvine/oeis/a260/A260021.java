package irvine.oeis.a260;

import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006872;
import irvine.oeis.a354.A354344;

/**
 * A260021 Solutions to phi(n) = phi(sigma(n)) that are not given by Theorem 3 of Golomb's manuscript.
 * @author Gregory Morse
 */
public class A260021 extends FilterSequence {

  /** Construct the sequence. */
  public A260021() {
    super(1, new A006872(), n -> !A354344.matches(n));
  }
}
