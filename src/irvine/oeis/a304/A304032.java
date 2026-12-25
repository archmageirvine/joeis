package irvine.oeis.a304;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A304032 Number of ways to write 2*n as p + 2^k + 3^m with p prime and 2^k + 3^m a product of at most two distinct primes, where k and m are nonnegative integers.
 * @author Gregory Morse
 */
public class A304032 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A304032() {
    super(1, n -> 2 * n, k -> Z.valueOf(2).pow(k),
      k -> Z.valueOf(3).pow(k), n -> 1, 1, false,
      k -> Predicates.SQUARE_FREE.is(k) && Functions.OMEGA.i(k) <= 2);
  }
}
