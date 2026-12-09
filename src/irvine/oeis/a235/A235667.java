package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235667 Number of (3+1)X(n+1) 0..3 arrays with the difference between each 2X2 subblock maximum and minimum lexicographically nondecreasing columnwise and nonincreasing rowwise.
 * @author Gregory Morse
 */
public class A235667 extends ArraySelector {

  /** Construct the sequence. */
  public A235667() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 4, Score.RANGE, false, true), 1, n -> new int[] {4, n + 1});
  }
}
