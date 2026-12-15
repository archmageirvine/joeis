package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265798
 * @author Gregory Morse
 */
public class A265798 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265798() {
    super(CR.PHI, Side.UPPER, true);
  }
}
