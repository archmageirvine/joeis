package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265793
 * @author Gregory Morse
 */
public class A265793 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265793() {
    super(CR.valueOf(8).sqrt(), Side.UPPER, false);
  }
}
