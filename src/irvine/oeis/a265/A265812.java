package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265812 Numerators of primes-only best approximates (POBAs) to Pi; see Comments.
 * @author Gregory Morse
 */
public class A265812 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265812() {
    super(CR.PI, Side.BOTH, true);
  }
}
