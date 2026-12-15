package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265796
 * @author Gregory Morse
 */
public class A265796 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265796() {
    super(CR.PHI, Side.LOWER, true);
  }
}
