package irvine.oeis.a283;

import irvine.math.cr.CR;
import irvine.oeis.triangle.BeattyRankArray;

/**
 * A283962 Interspersion of the signature sequence of sqrt(1/2).
 * @author Gregory Morse
 */
public class A283962 extends BeattyRankArray {

  /** Construct the sequence. */
  public A283962() {
    super(CR.SQRT2.inverse(), false);
  }
}
