package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A303660 Number of ways to write 2*n+1 as p + 3^k + 5^m, where p is a prime, and k and m are nonnegative integers.
 * @author Gregory Morse
 */
public class A303660 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A303660() {
    super(1, n -> 2 * n + 1, k -> Z.valueOf(3).pow(k),
      k -> Z.valueOf(5).pow(k), n -> 1, 1, false,
      null);
  }
}
