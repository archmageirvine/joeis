package irvine.oeis.a289;

import irvine.math.cr.CR;
import irvine.oeis.cons.ReciprocalBeattyRatio;

/**
 * A289032 Decimal expansion of the limiting ratio of consecutive terms of A288236.
 * @author Gregory Morse
 */
public class A289032 extends ReciprocalBeattyRatio {

  /** Construct the sequence. */
  public A289032() {
    super(CR.valueOf(6).sqrt().subtract(CR.valueOf(4).divide(CR.valueOf(5))));
  }
}
