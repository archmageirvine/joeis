package irvine.oeis.a283;

import irvine.math.cr.CR;
import irvine.oeis.triangle.BeattyRankArray;

/**
 * A283939 Interspersion of the signature sequence of sqrt(2).
 * @author Gregory Morse
 */
public class A283939 extends BeattyRankArray {

  /** Construct the sequence. */
  public A283939() {
    super(CR.SQRT2, false);
  }
}
