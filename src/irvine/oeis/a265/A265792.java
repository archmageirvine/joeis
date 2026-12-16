package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265792 Numerators of upper primes-only best approximates (POBAs) to sqrt(8); see Comments.
 * @author Gregory Morse
 */
public class A265792 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265792() {
    super(CR.valueOf(8).sqrt(), Side.UPPER, true);
  }
}
