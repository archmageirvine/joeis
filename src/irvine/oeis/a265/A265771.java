package irvine.oeis.a265;

import irvine.math.q.Q;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265771 Denominators of primes-only best approximates (POBAs) to 6; see Comments.
 * @author Gregory Morse
 */
public class A265771 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265771() {
    super(new Q(6), Side.BOTH, false);
  }
}
