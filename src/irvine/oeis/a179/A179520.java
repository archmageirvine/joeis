package irvine.oeis.a179;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A179520 Primes p containing no zero digits and such that p+1 is divisible by every digit of p.
 * @author Gregory Morse
 */
public class A179520 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A179520() {
    super(1, p -> p.toString().chars().allMatch(c -> c != '0' && p.add(1).mod(c - '0') == 0));
  }
}
