package irvine.oeis.a155;

import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A155860 Number of ways to write 2n-1 as p + 2^x + 3*2^y with p an odd prime and x,y positive integers.
 * @author Gregory Morse
 */
public class A155860 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A155860() {
    super(1, n -> 2 * n - 1, k -> Z.valueOf(2).pow(k + 1L),
      k -> Z.valueOf(2).pow(k + 1L), n -> 3, 1, true,
      null);
  }
}
