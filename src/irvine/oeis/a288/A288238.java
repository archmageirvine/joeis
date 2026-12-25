package irvine.oeis.a288;

import irvine.math.cr.CR;
import irvine.oeis.cons.ReciprocalBeattyRatio;

/**
 * A288238 Decimal expansion of the limiting ratio of consecutive terms of A288135.
 * @author Gregory Morse
 */
public class A288238 extends ReciprocalBeattyRatio {

  /** Construct the sequence. */
  public A288238() {
    super(CR.valueOf(7).divide(CR.THREE).sqrt());
  }
}
