package irvine.oeis.a269;

import irvine.oeis.FilterSequence;
import irvine.oeis.a167.A167436;

/**
 * A269836 Primes p of the form k^(2*k) + 1.
 * @author Georg Fischer
 */
public class A269836 extends FilterSequence {

  /** Construct the sequence. */
  public A269836() {
    super(1, new A167436(), PRIME);
  }
}
