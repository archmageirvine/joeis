package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235434 Number of (n+1)X(3+1) 0..2 arrays with the difference between each 2X2 subblock maximum and minimum lexicographically nondecreasing rowwise and columnwise.
 * @author Gregory Morse
 */
public class A235434 extends ArraySelector {

  /** Construct the sequence. */
  public A235434() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 3, Score.RANGE, true, true), 1, n -> new int[] {n + 1, 4});
  }
}
