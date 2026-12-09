package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235817 Number of (n+1)X(3+1) 0..3 arrays with the difference of the upper and lower median value of each 2X2 subblock in lexicographically nondecreasing order columnwise and nonincreasing rowwise.
 * @author Gregory Morse
 */
public class A235817 extends ArraySelector {

  /** Construct the sequence. */
  public A235817() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 4, Score.UPPER_MINUS_LOWER, false, true), 1, n -> new int[] {n + 1, 4});
  }
}
