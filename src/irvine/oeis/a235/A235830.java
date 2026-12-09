package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235830 Number of (n+1) X (3+1) 0..2 arrays with the difference of the upper median and minimum value of each 2 X 2 subblock in lexicographically nondecreasing order columnwise and nonincreasing rowwise.
 * @author Gregory Morse
 */
public class A235830 extends ArraySelector {

  /** Construct the sequence. */
  public A235830() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 3, Score.UPPER_MINUS_MINIMUM, false, true), 1, n -> new int[] {n + 1, 4});
  }
}
