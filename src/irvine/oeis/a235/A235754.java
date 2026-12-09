package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235754 Number of (n+1)X(3+1) 0..2 arrays with the sum of each 2X2 subblock two median terms lexicographically nondecreasing columnwise and nonincreasing rowwise.
 * @author Gregory Morse
 */
public class A235754 extends ArraySelector {

  /** Construct the sequence. */
  public A235754() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 3, Score.SUM_MEDIANS, false, true), 1, n -> new int[] {n + 1, 4});
  }
}
