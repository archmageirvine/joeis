package irvine.oeis.a157;

import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A157225 Number of ways to write the n-th positive odd integer in the form p+2^x+7*2^y with p a prime congruent to 5 mod 6 and x,y positive integers.
 * @author Gregory Morse
 */
public class A157225 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A157225() {
    super(1, n -> 2 * n - 1, k -> Z.ONE.shiftLeft(k + 1),
      k -> Z.ONE.shiftLeft(k + 1), n -> 7, 1, true,
      null, false, p -> p % 6 == 5);
  }
}
