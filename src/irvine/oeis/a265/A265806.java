package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265806
 * @author Gregory Morse
 */
public class A265806 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265806() {
    super(CR.PHI.inverse(), Side.BOTH, true);
  }
}
