package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265816 Numerators of upper primes-only best approximates (POBAs) to e; see Comments.
 * @author Gregory Morse
 */
public class A265816 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265816() {
    super(CR.E, Side.UPPER, true);
  }
}
