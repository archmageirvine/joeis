package irvine.oeis.a236;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236279 Number of (n+1)X(2+1) 0..2 arrays with 2X2 subblock sum of squares lexicographically nondecreasing rowwise and columnwise.
 * @author Gregory Morse
 */
public class A236279 extends ArraySelector {

  /** Construct the sequence. */
  public A236279() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 3, Score.SUM_OF_SQUARES, true, true), 1, n -> new int[] {n + 1, 3});
  }
}
