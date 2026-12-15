package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265791
 * @author Gregory Morse
 */
public class A265791 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265791() {
    super(CR.valueOf(8).sqrt(), Side.LOWER, false);
  }
}
