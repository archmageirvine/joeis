package irvine.oeis.a304;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A304031 Number of ways to write 2*n as p + 2^k + 5^m with p prime and 2^k + 5^m a product of at most three distinct primes, where k and m are nonnegative integers.
 * @author Gregory Morse
 */
public class A304031 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A304031() {
    super(1, n -> 2 * n, k -> Z.valueOf(2).pow(k),
      k -> Z.valueOf(5).pow(k), n -> 1, 1, false,
      k -> Predicates.SQUARE_FREE.is(k) && Functions.OMEGA.i(k) <= 3);
  }
}
