package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265779 Denominators of lower primes-only best approximates (POBAs) to sqrt(3); see Comments.
 * @author Gregory Morse
 */
public class A265779 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265779() {
    super(CR.valueOf(3).sqrt(), Side.LOWER, false);
  }
}
