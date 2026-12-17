package irvine.oeis.a091;

import irvine.oeis.a038.A038397;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A091314 Primes in A038397 (concatenate first n squares in reverse order).
 * @author Georg Fischer
 */
public class A091314 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A091314() {
    super(new A038397());
  }
}
