package irvine.oeis.a165;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A165353 Primes p such that p+(p^2-1)/8 is a prime number.
 * @author Gregory Morse
 */
public class A165353 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A165353() {
    super(1, p -> p.isOdd() && p.add(p.square().subtract(1).divide(8)).isProbablePrime());
  }
}
