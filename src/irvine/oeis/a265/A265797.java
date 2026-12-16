package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265797 Denominator of lower primes-only best approximates (POBAs) to the golden ratio, phi (A001622); see Comments.
 * @author Gregory Morse
 */
public class A265797 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265797() {
    super(CR.PHI, Side.LOWER, false);
  }
}
