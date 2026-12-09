package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235424 Number of (4+1)X(n+1) 0..2 arrays with 2X2 subblock sum of squares lexicographically nondecreasing rowwise and nonincreasing columnwise.
 * @author Gregory Morse
 */
public class A235424 extends ArraySelector {

  /** Construct the sequence. */
  public A235424() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 3, Score.SUM_OF_SQUARES, true, false), 1, n -> new int[] {5, n + 1});
  }
}
