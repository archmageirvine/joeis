package irvine.oeis.a288;

import irvine.math.cr.CR;
import irvine.oeis.cons.ReciprocalBeattyRatio;

/**
 * A288935 Decimal expansion of the limiting ratio of consecutive terms of A288233.
 * @author Gregory Morse
 */
public class A288935 extends ReciprocalBeattyRatio {

  /** Construct the sequence. */
  public A288935() {
    super(CR.EIGHT.divide(CR.THREE).sqrt());
  }
}
