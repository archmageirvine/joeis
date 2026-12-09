package irvine.oeis.a236;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236079 Number of (n+1)X(3+1) 0..2 arrays with the sum of each 2X2 subblock maximum and minimum lexicographically nondecreasing rowwise and columnwise.
 * @author Gregory Morse
 */
public class A236079 extends ArraySelector {

  /** Construct the sequence. */
  public A236079() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 3, Score.SUM_EXTREMES, true, true), 1, n -> new int[] {n + 1, 4});
  }
}
