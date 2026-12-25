package irvine.oeis.a304;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A304081 Number of ways to write n as p + 2^k + (1+(n mod 2))*5^m, where p is an odd prime, and k and m are nonnegative integers with 2^k + (1+(n mod 2))*5^m squarefree.
 * @author Gregory Morse
 */
public class A304081 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A304081() {
    super(1, n -> n, k -> Z.valueOf(2).pow(k),
      k -> Z.valueOf(5).pow(k), n -> 1 + (n & 1), 1, true,
      Predicates.SQUARE_FREE::is);
  }
}
