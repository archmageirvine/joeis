package irvine.oeis.a304;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A304034 Number of ways to write n as p + 2^k + (1+(n mod 2))*3^m with p prime, where k and m are positive integers with 2^k + (1+(n mod 2))*3^m squarefree.
 * @author Gregory Morse
 */
public class A304034 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A304034() {
    super(1, n -> n, k -> Z.valueOf(2).pow(k + 1L),
      k -> Z.valueOf(3).pow(k + 1L), n -> 1 + (n & 1), 1, false,
      Predicates.SQUARE_FREE::is);
  }
}
