package irvine.oeis.a131;

import irvine.oeis.PrimeSubstringSequence;

/**
 * A131648 Primes &gt; 100 in which every multi-digit substring is also prime.
 * @author Georg Fischer
 */
public class A131648 extends PrimeSubstringSequence {

  /** Construct the sequence. */
  public A131648() {
    super(2, 3, false, false);
  }
}
