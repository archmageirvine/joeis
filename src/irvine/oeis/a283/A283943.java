package irvine.oeis.a283;

import irvine.math.cr.CR;
import irvine.oeis.triangle.BeattyRankArray;

/**
 * A283943 Interspersion of the signature sequence of e (a rectangular array, by antidiagonals).
 * @author Gregory Morse
 */
public class A283943 extends BeattyRankArray {

  /** Construct the sequence. */
  public A283943() {
    super(CR.E, false);
  }
}
