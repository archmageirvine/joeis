package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265817 Denominators of upper primes-only best approximates (POBAs) to e; see Comments.
 * @author Gregory Morse
 */
public class A265817 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265817() {
    super(CR.E, Side.UPPER, false);
  }
}
