package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265773 Denominators of lower primes-only best approximates (POBAs) to sqrt(2); see Comments.
 * @author Gregory Morse
 */
public class A265773 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265773() {
    super(CR.valueOf(2).sqrt(), Side.LOWER, false);
  }
}
