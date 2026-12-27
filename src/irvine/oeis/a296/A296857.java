package irvine.oeis.a296;

import irvine.math.partition.PrimeIndexArithmetic;
import irvine.oeis.LambdaSequence;

/**
 * A296857 For any number n &gt; 0, let f(n) be the function that associates k to the prime(k)-adic valuation of n (where prime(k) denotes the k-th prime); f establishes a bijection between the positive numbers and the arithmetic functions with nonnegative integer values and a finite number of nonzero values; let g be the inverse of f; a(n) = g(f(n) * f(n)) (where i * j denotes the Dirichlet convolution of i and j).
 * @author Gregory Morse
 */
public class A296857 extends LambdaSequence {

  /** Construct the sequence. */
  public A296857() {
    super(1, n -> PrimeIndexArithmetic.dirichlet(n, n));
  }
}
