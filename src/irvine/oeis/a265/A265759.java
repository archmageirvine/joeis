package irvine.oeis.a265;

import irvine.math.q.Q;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265759 Numerators of primes-only best approximates (POBAs) to 1; see Comments.
 * @author Gregory Morse
 */
public class A265759 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265759() {
    super(Q.ONE, Side.BOTH, true);
  }
}
