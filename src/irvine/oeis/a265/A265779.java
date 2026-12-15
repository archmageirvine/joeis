package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265779
 * @author Gregory Morse
 */
public class A265779 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265779() {
    super(CR.valueOf(3).sqrt(), Side.LOWER, false);
  }
}
