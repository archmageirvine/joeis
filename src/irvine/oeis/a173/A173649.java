package irvine.oeis.a173;

import irvine.oeis.FilterSequence;
import irvine.oeis.a049.A049541;
import irvine.oeis.a118.A118385;
import irvine.oeis.prime.LargePrimePredicate;

/**
 * A173649 Primes found in decimal expansion of 1/Pi.
 * @author Georg Fischer
 */
public class A173649 extends FilterSequence {

  /** Construct the sequence. */
  public A173649() {
    super(1, new A118385(1, new A049541(), 10), new LargePrimePredicate());
  }
}
