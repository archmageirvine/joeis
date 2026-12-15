package irvine.oeis.a265;

import irvine.math.cr.CR;
import irvine.oeis.PrimeRatioApproximations;

/**
 * A265778
 * @author Gregory Morse
 */
public class A265778 extends PrimeRatioApproximations {

  /** Construct the sequence. */
  public A265778() {
    super(CR.valueOf(3).sqrt(), Side.LOWER, true);
  }
}
