package irvine.oeis.a225;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A225518 Number of ways to express 2n+1 as p + 8*q, with p and q primes.
 * @author Gregory Morse
 */
public class A225518 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A225518() {
    super(0, n -> 2 * n + 1, k -> Functions.PRIME.z(k + 1L),
      k -> k == 0 ? Z.ZERO : null, n -> 1, 8, false,
      null);
  }
}
