package irvine.oeis.a289;

import irvine.math.cr.CR;
import irvine.oeis.cons.ReciprocalBeattyRatio;

/**
 * A289848 Decimal expansion of the limiting ratio of consecutive terms of A289245.
 * @author Gregory Morse
 */
public class A289848 extends ReciprocalBeattyRatio {

  /** Construct the sequence. */
  public A289848() {
    super(CR.FIVE.sqrt().add(CR.THREE).divide(CR.TWO), CR.ONE.negate());
  }
}
