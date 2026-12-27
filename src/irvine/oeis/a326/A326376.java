package irvine.oeis.a326;

import irvine.math.partition.PrimeIndexArithmetic;
import irvine.oeis.triangle.LambdaTable;

/**
 * A326376 Square array T(n, k) read by antidiagonals upwards, n &gt; 0 and k &gt; 0: for any number n &gt; 0, let f(n) be the polynomial of a single indeterminate x where the coefficient of x^e is the prime(1+e)-adic valuation of n (where prime(k) denotes the k-th prime); f establishes a bijection between the positive numbers and the polynomials of a single indeterminate x with nonnegative integer coefficients; let g be the inverse of f; T(n, k) = g(f(n) o f(k)) (where o denotes function composition).
 * @author Gregory Morse
 */
public class A326376 extends LambdaTable {

  /** Construct the sequence. */
  public A326376() {
    super(1, 1, n -> new Integer[] {1, n}, (n, k) -> PrimeIndexArithmetic.compose(n + 1L - k, k));
  }
}
