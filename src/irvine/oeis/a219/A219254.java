package irvine.oeis.a219;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A219254 Number of ways to express 2n+1 as p+4q with p, q primes.
 * @author Gregory Morse
 */
public class A219254 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A219254() {
    super(0, n -> 2 * n + 1, k -> Functions.PRIME.z(k + 1L),
      k -> k == 0 ? Z.ZERO : null, n -> 1, 4, false,
      null);
  }
}
