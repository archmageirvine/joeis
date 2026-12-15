package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265813
 * @author Gregory Morse
 */
public class A265813 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265813() {
    super(CR.PI, Side.BOTH, false);
  }
}
