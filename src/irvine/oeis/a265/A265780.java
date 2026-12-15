package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265780
 * @author Gregory Morse
 */
public class A265780 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265780() {
    super(CR.valueOf(3).sqrt(), Side.UPPER, true);
  }
}
