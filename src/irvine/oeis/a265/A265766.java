package irvine.oeis.a265;

import irvine.math.q.Q;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265766 Numerators of lower primes-only best approximates (POBAs) to 5; see Comments.
 * @author Gregory Morse
 */
public class A265766 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265766() {
    super(new Q(5), Side.LOWER, true);
  }
}
