package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265774
 * @author Gregory Morse
 */
public class A265774 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265774() {
    super(CR.valueOf(2).sqrt(), Side.UPPER, true);
  }
}
