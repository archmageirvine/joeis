package irvine.oeis.a167;

import irvine.math.cr.CR;
import irvine.oeis.triangle.BeattyRankArray;

/**
 * A167267 Interspersion of the signature sequence of (1+sqrt(5))/2.
 * @author Gregory Morse
 */
public class A167267 extends BeattyRankArray {

  /** Construct the sequence. */
  public A167267() {
    super(CR.PHI, false);
  }
}
