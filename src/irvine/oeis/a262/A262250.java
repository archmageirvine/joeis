package irvine.oeis.a262;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A262250 Primes having exactly one digit in {1, 3, 7, 9}.
 * @author Gregory Morse
 */
public class A262250 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A262250() {
    super(1, p -> p.toString().chars().filter(c -> c == '1' || c == '3' || c == '7' || c == '9').count() == 1);
  }
}
