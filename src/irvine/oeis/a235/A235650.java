package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235650 Number of (n+1)X(2+1) 0..3 arrays with 2X2 subblock sum of squares lexicographically nondecreasing rowwise and columnwise.
 * @author Gregory Morse
 */
public class A235650 extends ArraySelector {

  /** Construct the sequence. */
  public A235650() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 4, Score.SUM_OF_SQUARES, true, true), 1, n -> new int[] {n + 1, 3});
  }
}
