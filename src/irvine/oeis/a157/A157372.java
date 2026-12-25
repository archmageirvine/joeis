package irvine.oeis.a157;

import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A157372 Number of ways to write the (n+50)-th positive odd integer in the form p+2^x+51*2^y with p an odd prime and x,y positive integers.
 * @author Gregory Morse
 */
public class A157372 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A157372() {
    super(1, n -> 2 * n + 99, k -> Z.valueOf(2).pow(k + 1L),
      k -> Z.valueOf(2).pow(k + 1L), n -> 51, 1, true,
      null);
  }
}
