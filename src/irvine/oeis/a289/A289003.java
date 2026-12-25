package irvine.oeis.a289;

import irvine.math.cr.CR;
import irvine.oeis.cons.ReciprocalBeattyRatio;

/**
 * A289003 Decimal expansion of the limiting ratio of consecutive terms of A288234.
 * @author Gregory Morse
 */
public class A289003 extends ReciprocalBeattyRatio {

  /** Construct the sequence. */
  public A289003() {
    super(CR.valueOf(7).sqrt().subtract(CR.ONE));
  }
}
