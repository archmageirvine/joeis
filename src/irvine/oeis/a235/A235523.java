package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235523 Number of (3+1) X (n+1) 0..3 arrays with 2 X 2 subblock sum of squares lexicographically nondecreasing rowwise and nonincreasing columnwise.
 * @author Gregory Morse
 */
public class A235523 extends ArraySelector {

  /** Construct the sequence. */
  public A235523() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 4, Score.SUM_OF_SQUARES, true, false), 1, n -> new int[] {4, n + 1});
  }
}
