package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265785 Denominators of lower primes-only best approximates (POBAs) to sqrt(5); see Comments.
 * @author Gregory Morse
 */
public class A265785 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265785() {
    super(CR.valueOf(5).sqrt(), Side.LOWER, false);
  }
}
