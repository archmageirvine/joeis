package irvine.oeis.a265;

import irvine.math.q.Q;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265764 Denominators of primes-only best approximates (POBAs) to 3; see Comments.
 * @author Gregory Morse
 */
public class A265764 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265764() {
    super(new Q(3), Side.BOTH, false);
  }
}
