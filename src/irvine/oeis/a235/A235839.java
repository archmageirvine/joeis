package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235839 Number of (n+1)X(2+1) 0..2 arrays with the sum of each 2X2 subblock two extreme terms minus its two median terms lexicographically nondecreasing rowwise and columnwise.
 * @author Gregory Morse
 */
public class A235839 extends ArraySelector {

  /** Construct the sequence. */
  public A235839() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 3, Score.EXTREMES_MINUS_MEDIANS, true, true), 1, n -> new int[] {n + 1, 3});
  }
}
