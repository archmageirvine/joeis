package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265811 Denominators of upper primes-only best approximates (POBAs) to Pi; see Comments.
 * @author Gregory Morse
 */
public class A265811 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265811() {
    super(CR.PI, Side.UPPER, false);
  }
}
