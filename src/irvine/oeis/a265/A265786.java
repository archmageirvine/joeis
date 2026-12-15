package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265786
 * @author Gregory Morse
 */
public class A265786 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265786() {
    super(CR.valueOf(5).sqrt(), Side.UPPER, true);
  }
}
