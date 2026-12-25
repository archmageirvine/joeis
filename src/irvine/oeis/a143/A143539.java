package irvine.oeis.a143;

import irvine.math.z.Z;
import irvine.oeis.transform.PrimeAndTwoSummands;

/**
 * A143539 Number of ways to express 2n-1 as p+2a^2; p prime, a &gt; 0.
 * @author Gregory Morse
 */
public class A143539 extends PrimeAndTwoSummands {

  /** Construct the sequence. */
  public A143539() {
    super(1, n -> 2 * n - 1, k -> Z.valueOf(k + 1L).square().multiply2(),
      k -> k == 0 ? Z.ZERO : null, n -> 1, 1, false,
      null);
  }
}
