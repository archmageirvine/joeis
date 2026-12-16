package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265781 Denominators of upper primes-only best approximates (POBAs) to sqrt(3); see Comments.
 * @author Gregory Morse
 */
public class A265781 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265781() {
    super(CR.valueOf(3).sqrt(), Side.UPPER, false);
  }
}
