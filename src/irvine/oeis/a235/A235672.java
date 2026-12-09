package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235672 Number of (n+1)X(n+1) 0..1 arrays with the difference between each 2X2 subblock maximum and minimum lexicographically nondecreasing columnwise and nonincreasing rowwise.
 * @author Gregory Morse
 */
public class A235672 extends ArraySelector {

  /** Construct the sequence. */
  public A235672() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 2, Score.RANGE, false, true), 1, n -> new int[] {n + 1, n + 1});
  }
}
