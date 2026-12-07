package irvine.oeis.a283;

import irvine.math.cr.CR;
import irvine.oeis.triangle.BeattyRankArray;

/**
 * A283941 Interspersion of the signature sequence of sqrt(5).
 * @author Gregory Morse
 */
public class A283941 extends BeattyRankArray {

  /** Construct the sequence. */
  public A283941() {
    super(CR.FIVE.sqrt(), false);
  }
}
