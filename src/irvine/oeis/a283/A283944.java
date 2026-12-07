package irvine.oeis.a283;

import irvine.math.cr.CR;
import irvine.oeis.triangle.BeattyRankArray;

/**
 * A283944 Interspersion of the signature sequence of Pi (rectangular array by antidiagonals).
 * @author Gregory Morse
 */
public class A283944 extends BeattyRankArray {

  /** Construct the sequence. */
  public A283944() {
    super(CR.PI, false);
  }
}
