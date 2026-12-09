package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235787 Number of (4+1) X (n+1) 0..2 arrays with the difference of the upper and lower median value of each 2 X 2 subblock in lexicographically nondecreasing order columnwise and nonincreasing rowwise.
 * @author Gregory Morse
 */
public class A235787 extends ArraySelector {

  /** Construct the sequence. */
  public A235787() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 3, Score.UPPER_MINUS_LOWER, false, true), 1, n -> new int[] {5, n + 1});
  }
}
