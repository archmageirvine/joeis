package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265815
 * @author Gregory Morse
 */
public class A265815 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265815() {
    super(CR.E, Side.LOWER, false);
  }
}
