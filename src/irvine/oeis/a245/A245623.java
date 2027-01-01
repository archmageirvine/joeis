package irvine.oeis.a245;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A245623 Primes having more digits 3's than 1's.
 * @author Gregory Morse
 */
public class A245623 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A245623() {
    super(1, p -> p.toString().chars().filter(c -> c == '3').count() > p.toString().chars().filter(c -> c == '1').count());
  }
}
