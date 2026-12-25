package irvine.oeis.a288;

import irvine.math.cr.CR;
import irvine.oeis.cons.ReciprocalBeattyRatio;

/**
 * A288241 Decimal expansion of the limiting ratio of consecutive terms of A288231.
 * @author Gregory Morse
 */
public class A288241 extends ReciprocalBeattyRatio {

  /** Construct the sequence. */
  public A288241() {
    super(CR.FOUR.log().divide(CR.THREE).exp());
  }
}
