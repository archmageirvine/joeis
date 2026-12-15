package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265807
 * @author Gregory Morse
 */
public class A265807 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265807() {
    super(CR.PHI.inverse(), Side.BOTH, false);
  }
}
