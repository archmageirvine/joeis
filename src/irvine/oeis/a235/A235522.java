package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235522 Number of (2+1)X(n+1) 0..3 arrays with 2X2 subblock sum of squares lexicographically nondecreasing rowwise and nonincreasing columnwise.
 * @author Gregory Morse
 */
public class A235522 extends ArraySelector {

  /** Construct the sequence. */
  public A235522() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 4, Score.SUM_OF_SQUARES, true, false), 1, n -> new int[] {3, n + 1});
  }
}
