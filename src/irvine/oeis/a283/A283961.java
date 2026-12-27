package irvine.oeis.a283;

import irvine.math.cr.CR;
import irvine.oeis.triangle.BeattyRankArray;

/**
 * A283961 Rank array, R, of (golden ratio)^2, by antidiagonals.
 * @author Gregory Morse
 */
public class A283961 extends BeattyRankArray {

  /** Construct the sequence. */
  public A283961() {
    super(CR.PHI.square(), true);
  }
}
