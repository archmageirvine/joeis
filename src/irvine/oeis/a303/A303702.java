package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A303702 Number of ways to write 2*n as p + 2^k + 3^m, where p is a prime, and k and m are nonnegative integers.
 * @author Gregory Morse
 */
public class A303702 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A303702() {
    super(1, n -> 2 * n, k -> Z.valueOf(2).pow(k),
      k -> Z.valueOf(3).pow(k), n -> 1, 1, false,
      null);
  }
}
