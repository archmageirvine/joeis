package irvine.oeis.a280;

import irvine.oeis.a132.A132934;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A280419 Primes in A132934.
 * @author Georg Fischer
 */
public class A280419 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A280419() {
    super(new A132934());
  }
}
