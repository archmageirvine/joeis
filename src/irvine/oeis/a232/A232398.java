package irvine.oeis.a232;

import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A232398 Number of ways to write n = p + (2^k - k) + (2^m - m) with p prime and 0 &lt; k &lt;= m.
 * @author Gregory Morse
 */
public class A232398 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A232398() {
    super(1, n -> n, k -> Z.ONE.shiftLeft(k + 1L).subtract(k + 1L),
      k -> Z.ONE.shiftLeft(k + 1L).subtract(k + 1L), n -> 1, 1, false,
      null, true, null);
  }
}
