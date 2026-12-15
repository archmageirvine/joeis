package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265814
 * @author Gregory Morse
 */
public class A265814 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265814() {
    super(CR.E, Side.LOWER, true);
  }
}
