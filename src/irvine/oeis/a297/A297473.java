package irvine.oeis.a297;

import irvine.math.partition.PrimeIndexArithmetic;
import irvine.oeis.LambdaSequence;

/**
 * A297473 For any number n &gt; 0, let f(n) be the polynomial of a single indeterminate x where the coefficient of x^e is the prime(1+e)-adic valuation of n (where prime(k) denotes the k-th prime); f establishes a bijection between the positive numbers and the polynomials of a single indeterminate x with nonnegative integer coefficients; let g be the inverse of f; a(n) = g(f(n)^2).
 * @author Gregory Morse
 */
public class A297473 extends LambdaSequence {

  /** Construct the sequence. */
  public A297473() {
    super(1, n -> PrimeIndexArithmetic.multiply(n, n));
  }
}
