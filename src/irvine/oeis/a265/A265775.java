package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265775 Denominators of upper primes-only best approximates (POBAs) to sqrt(2); see Comments.
 * @author Gregory Morse
 */
public class A265775 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265775() {
    super(CR.valueOf(2).sqrt(), Side.UPPER, false);
  }
}
