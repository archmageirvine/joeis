package irvine.oeis.a091;

import irvine.oeis.a038.A038395;
import irvine.oeis.prime.PrimeSubsequence;

/**
 * A091308 Primes in A038395 (concatenate first n odd numbers in reverse order).
 * @author Georg Fischer
 */
public class A091308 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A091308() {
    super(new A038395());
  }
}
