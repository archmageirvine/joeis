package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265810 Numerators of upper primes-only best approximates (POBAs) to Pi; see Comments.
 * @author Gregory Morse
 */
public class A265810 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265810() {
    super(CR.PI, Side.UPPER, true);
  }
}
