package irvine.oeis.a288;

import irvine.math.cr.CR;
import irvine.oeis.cons.ReciprocalBeattyRatio;

/**
 * A288242 Decimal expansion of the limiting ratio of consecutive terms of A288232.
 * @author Gregory Morse
 */
public class A288242 extends ReciprocalBeattyRatio {

  /** Construct the sequence. */
  public A288242() {
    super(CR.E.multiply(3).divide(CR.FIVE));
  }
}
