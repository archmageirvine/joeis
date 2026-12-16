package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265798 Numerators of upper primes-only best approximates (POBAs) to the golden ratio, phi (A001622); see Comments.
 * @author Gregory Morse
 */
public class A265798 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265798() {
    super(CR.PHI, Side.UPPER, true);
  }
}
