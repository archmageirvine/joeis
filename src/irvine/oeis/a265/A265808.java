package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265808 Numerators of lower primes-only best approximates (POBAs) to Pi; see Comments.
 * @author Gregory Morse
 */
public class A265808 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265808() {
    super(CR.PI, Side.LOWER, true);
  }
}
