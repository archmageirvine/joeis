package irvine.oeis.a303;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A303998 Number of ways to write 2*n+1 as p + 2^k + binomial(2*m,m), where p is a prime, and k and m are positive integers.
 * @author Gregory Morse
 */
public class A303998 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A303998() {
    super(1, n -> 2 * n + 1, k -> Z.valueOf(2).pow(k + 1L),
      k -> Binomial.binomial(2 * (k + 1L), k + 1L), n -> 1, 1, false,
      null);
  }
}
