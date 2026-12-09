package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235836 Number of (4+1)X(n+1) 0..2 arrays with the difference of the upper median and minimum value of each 2X2 subblock in lexicographically nondecreasing order columnwise and nonincreasing rowwise.
 * @author Gregory Morse
 */
public class A235836 extends ArraySelector {

  /** Construct the sequence. */
  public A235836() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 3, Score.UPPER_MINUS_MINIMUM, false, true), 1, n -> new int[] {5, n + 1});
  }
}
