package irvine.oeis.a283;

import irvine.math.cr.CR;
import irvine.oeis.triangle.BeattyRankArray;

/**
 * A283940 Interspersion of the signature sequence of sqrt(3).
 * @author Gregory Morse
 */
public class A283940 extends BeattyRankArray {

  /** Construct the sequence. */
  public A283940() {
    super(CR.valueOf(3).sqrt(), false);
  }
}
