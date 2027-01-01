package irvine.oeis.a088;

import irvine.oeis.FilterSequence;

/**
 * A088051 Primes in A088049.
 * @author Sean A. Irvine
 */
public class A088051 extends FilterSequence {

  /** Construct the sequence. */
  public A088051() {
    super(1, new A088049(), PRIME);
  }
}
