package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235777 Number of (n+1)X(2+1) 0..3 arrays with the sum of each 2X2 subblock two extreme terms minus its two median terms lexicographically nondecreasing columnwise and nonincreasing rowwise.
 * @author Gregory Morse
 */
public class A235777 extends ArraySelector {

  /** Construct the sequence. */
  public A235777() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 4, Score.EXTREMES_MINUS_MEDIANS, false, true), 1, n -> new int[] {n + 1, 3});
  }
}
