package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A303821 Number of ways to write 2*n as p + 2^x + 5^y, where p is a prime, and x and y are nonnegative integers.
 * @author Gregory Morse
 */
public class A303821 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A303821() {
    super(1, n -> 2 * n, k -> Z.valueOf(2).pow(k),
      k -> Z.valueOf(5).pow(k), n -> 1, 1, false,
      null);
  }
}
