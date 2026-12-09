package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235822 Number of (n+1)X(2+1) 0..3 arrays with the difference of the upper median and minimum value of each 2X2 subblock in lexicographically nondecreasing order columnwise and nonincreasing rowwise.
 * @author Gregory Morse
 */
public class A235822 extends ArraySelector {

  /** Construct the sequence. */
  public A235822() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 4, Score.UPPER_MINUS_MINIMUM, false, true), 1, n -> new int[] {n + 1, 3});
  }
}
