package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A276415 Number of ways to write n as p + x^3 + y^4, where p is a prime, and x and y are nonnegative integers.
 * @author Gregory Morse
 */
public class A276415 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A276415() {
    super(1, n -> n, k -> Z.valueOf(k).pow(3),
      k -> Z.valueOf(k).pow(4), n -> 1, 1, false,
      null);
  }
}
