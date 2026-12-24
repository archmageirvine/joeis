package irvine.oeis.a403;

import irvine.oeis.FilterSequence;
import irvine.oeis.a214.A214514;

/**
 * A403598 Semiprimes of the form p^2 + q^2 + r^2, where p, q, r are primes.
 * @author Sean A. Irvine
 */
public class A403598 extends FilterSequence {

  /** Construct the sequence. */
  public A403598() {
    super(1, new A214514(), SEMIPRIME);
  }
}
