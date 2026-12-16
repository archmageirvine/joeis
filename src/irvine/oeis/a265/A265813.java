package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265813 Denominators of primes-only best approximates (POBAs) to Pi; see Comments.
 * @author Gregory Morse
 */
public class A265813 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265813() {
    super(CR.PI, Side.BOTH, false);
  }
}
