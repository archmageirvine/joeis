package irvine.oeis.a245;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A245622 Primes having more 1's digits than 3's.
 * @author Gregory Morse
 */
public class A245622 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A245622() {
    super(1, p -> p.toString().chars().filter(c -> c == '1').count() > p.toString().chars().filter(c -> c == '3').count());
  }
}
