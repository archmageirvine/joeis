package irvine.oeis.a283;

import irvine.math.cr.CR;
import irvine.oeis.triangle.BeattyRankArray;

/**
 * A283942 Rectangular array by antidiagonals: interspersion of the signature sequence of sqrt(8).
 * @author Gregory Morse
 */
public class A283942 extends BeattyRankArray {

  /** Construct the sequence. */
  public A283942() {
    super(CR.valueOf(8).sqrt(), false);
  }
}
