package irvine.oeis.a179;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A179634 Primes p such that p + d and p - d are primes, where d is the sum of floors of square roots of the digits of p.
 * @author Gregory Morse
 */
public class A179634 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A179634() {
    super(1, p -> {
      final int d = p.toString().chars().map(c -> Functions.SQRT.i(c - '0')).sum();
      return p.add(d).isProbablePrime() && p.subtract(d).isProbablePrime();
    });
  }
}
