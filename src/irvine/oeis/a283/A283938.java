package irvine.oeis.a283;

import irvine.math.cr.CR;
import irvine.oeis.triangle.BeattyRankArray;

/**
 * A283938 Interspersion of the signature sequence of phi^2, where phi = (1 + sqrt(5))/2 = golden ratio.
 * @author Gregory Morse
 */
public class A283938 extends BeattyRankArray {

  /** Construct the sequence. */
  public A283938() {
    super(CR.PHI.square(), false);
  }
}
