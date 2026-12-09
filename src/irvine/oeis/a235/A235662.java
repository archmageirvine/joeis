package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235662 Number of (n+1)X(2+1) 0..3 arrays with the difference between each 2X2 subblock maximum and minimum lexicographically nondecreasing columnwise and nonincreasing rowwise.
 * @author Gregory Morse
 */
public class A235662 extends ArraySelector {

  /** Construct the sequence. */
  public A235662() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 4, Score.RANGE, false, true), 1, n -> new int[] {n + 1, 3});
  }
}
