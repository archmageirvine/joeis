package irvine.oeis.a289;

import irvine.math.cr.CR;
import irvine.oeis.cons.ReciprocalBeattyRatio;

/**
 * A289005 Decimal expansion of the limiting ratio of consecutive terms of A288235.
 * @author Gregory Morse
 */
public class A289005 extends ReciprocalBeattyRatio {

  /** Construct the sequence. */
  public A289005() {
    super(CR.E.sqrt());
  }
}
