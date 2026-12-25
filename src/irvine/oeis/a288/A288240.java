package irvine.oeis.a288;

import irvine.math.cr.CR;
import irvine.oeis.cons.ReciprocalBeattyRatio;

/**
 * A288240 Decimal expansion of the limiting ratio of consecutive terms of A288230.
 * @author Gregory Morse
 */
public class A288240 extends ReciprocalBeattyRatio {

  /** Construct the sequence. */
  public A288240() {
    super(CR.FIVE.divide(CR.TWO).sqrt());
  }
}
