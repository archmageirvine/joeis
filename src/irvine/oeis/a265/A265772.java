package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265772
 * @author Gregory Morse
 */
public class A265772 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265772() {
    super(CR.valueOf(2).sqrt(), Side.LOWER, true);
  }
}
