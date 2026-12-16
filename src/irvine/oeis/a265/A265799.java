package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265799 Denominators of upper primes-only best approximates (POBAs) to the golden ratio, phi (A001622); see Comments.
 * @author Gregory Morse
 */
public class A265799 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265799() {
    super(CR.PHI, Side.UPPER, false);
  }
}
