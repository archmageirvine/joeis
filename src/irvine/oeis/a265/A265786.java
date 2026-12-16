package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265786 Numerators of upper primes-only best approximates (POBAs) to sqrt(5); see Comments.
 * @author Gregory Morse
 */
public class A265786 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265786() {
    super(CR.valueOf(5).sqrt(), Side.UPPER, true);
  }
}
