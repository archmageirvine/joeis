package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235666 Number of (2+1) X (n+1) 0..3 arrays with the difference between each 2 X 2 subblock maximum and minimum lexicographically nondecreasing columnwise and nonincreasing rowwise.
 * @author Gregory Morse
 */
public class A235666 extends ArraySelector {

  /** Construct the sequence. */
  public A235666() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 4, Score.RANGE, false, true), 1, n -> new int[] {3, n + 1});
  }
}
