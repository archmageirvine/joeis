package irvine.oeis.a289;

import irvine.math.cr.CR;
import irvine.oeis.cons.ReciprocalBeattyRatio;

/**
 * A289033 Decimal expansion of the limiting ratio of consecutive terms of A288237.
 * @author Gregory Morse
 */
public class A289033 extends ReciprocalBeattyRatio {

  /** Construct the sequence. */
  public A289033() {
    super(CR.valueOf(11).sqrt().divide(CR.TWO));
  }
}
