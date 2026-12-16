package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265806 Numerators of primes-only best approximates (POBAs) to 1/(golden ratio) = 1/phi; see Comments.
 * @author Gregory Morse
 */
public class A265806 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265806() {
    super(CR.PHI.inverse(), Side.BOTH, true);
  }
}
