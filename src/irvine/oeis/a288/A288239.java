package irvine.oeis.a288;

import irvine.math.cr.CR;
import irvine.oeis.cons.ReciprocalBeattyRatio;

/**
 * A288239 Decimal expansion of the limiting ratio of consecutive terms of A288229.
 * @author Gregory Morse
 */
public class A288239 extends ReciprocalBeattyRatio {

  /** Construct the sequence. */
  public A288239() {
    super(CR.PI.divide(CR.TWO));
  }
}
