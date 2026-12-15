package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265790
 * @author Gregory Morse
 */
public class A265790 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265790() {
    super(CR.valueOf(8).sqrt(), Side.LOWER, true);
  }
}
