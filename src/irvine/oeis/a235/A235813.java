package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235813 Number of (n+1) X (2+1) 0..3 arrays with the sum of each 2 X 2 subblock two median terms lexicographically nondecreasing rowwise and columnwise.
 * @author Gregory Morse
 */
public class A235813 extends ArraySelector {

  /** Construct the sequence. */
  public A235813() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 4, Score.SUM_MEDIANS, true, true), 1, n -> new int[] {n + 1, 3});
  }
}
