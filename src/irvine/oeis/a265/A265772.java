package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265772 Numerators of lower primes-only best approximates (POBAs) to sqrt(2); see Comments.
 * @author Gregory Morse
 */
public class A265772 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265772() {
    super(CR.valueOf(2).sqrt(), Side.LOWER, true);
  }
}
