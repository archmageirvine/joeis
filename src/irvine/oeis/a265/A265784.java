package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265784 Numerators of lower primes-only best approximates (POBAs) to sqrt(5); see Comments.
 * @author Gregory Morse
 */
public class A265784 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265784() {
    super(CR.valueOf(5).sqrt(), Side.LOWER, true);
  }
}
