package irvine.oeis.a303;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A303997 Number of ways to write 2*n as p + 3^k + binomial(2*m,m), where p is a prime, and k and m are nonnegative integers.
 * @author Gregory Morse
 */
public class A303997 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A303997() {
    super(1, n -> 2 * n, k -> Z.valueOf(3).pow(k),
      k -> Binomial.binomial(2 * k, k), n -> 1, 1, false,
      null);
  }
}
