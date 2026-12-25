package irvine.oeis.a303;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A303949 Number of ways to write 2*n+1 as p + 2*(2^k+5^m) with p prime and 2^k+5^m a product of at most three distinct primes, where k and m are nonnegative integers.
 * @author Gregory Morse
 */
public class A303949 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A303949() {
    super(1, n -> 2 * n + 1, k -> Z.valueOf(2).pow(k),
      k -> Z.valueOf(5).pow(k), n -> 1, 2, false,
      k -> Predicates.SQUARE_FREE.is(k) && Functions.OMEGA.i(k) <= 3);
  }
}
