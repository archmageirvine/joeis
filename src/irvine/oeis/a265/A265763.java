package irvine.oeis.a265;

import irvine.math.q.Q;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265763 Numerators of primes-only best approximates (POBAs) to 3; see Comments.
 * @author Gregory Morse
 */
public class A265763 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265763() {
    super(new Q(3), Side.BOTH, true);
  }
}
