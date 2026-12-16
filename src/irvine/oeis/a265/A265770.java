package irvine.oeis.a265;

import irvine.math.q.Q;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265770 Numerators of primes-only best approximates (POBAs) to 6; see Comments.
 * @author Gregory Morse
 */
public class A265770 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265770() {
    super(new Q(6), Side.BOTH, true);
  }
}
