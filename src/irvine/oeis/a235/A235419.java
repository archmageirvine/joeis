package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235419 Number of (n+1)X(3+1) 0..2 arrays with 2X2 subblock sum of squares lexicographically nondecreasing rowwise and nonincreasing columnwise.
 * @author Gregory Morse
 */
public class A235419 extends ArraySelector {

  /** Construct the sequence. */
  public A235419() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 3, Score.SUM_OF_SQUARES, true, false), 1, n -> new int[] {n + 1, 4});
  }
}
