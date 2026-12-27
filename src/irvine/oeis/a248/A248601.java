package irvine.oeis.a248;

import irvine.math.partition.PrimeIndexArithmetic;
import irvine.oeis.triangle.LambdaTable;

/**
 * A248601 Square array T(n, k) read by antidiagonals, n &gt; 0 and k &gt; 0: for any number n &gt; 0, let f(n) be the function that associates k to the prime(k)-adic valuation of n (where prime(k) denotes the k-th prime); f establishes a bijection between the positive numbers and the arithmetic functions with nonnegative integer values and a finite number of nonzero values; let g be the inverse of f; T(n, k) = g(f(n) * f(k)) (where i * j denotes the Dirichlet convolution of i and j).
 * @author Gregory Morse
 */
public class A248601 extends LambdaTable {

  /** Construct the sequence. */
  public A248601() {
    super(1, 1, n -> new Integer[] {1, n}, (n, k) -> PrimeIndexArithmetic.dirichlet(k, n + 1L - k));
  }
}
