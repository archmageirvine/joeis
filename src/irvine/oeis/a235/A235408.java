package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235408 Number of (n+1)X(3+1) 0..1 arrays with 2X2 subblock sums lexicographically nondecreasing rowwise and nonincreasing columnwise.
 * @author Gregory Morse
 */
public class A235408 extends ArraySelector {

  /** Construct the sequence. */
  public A235408() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 2, Score.SUM, true, false), 1, n -> new int[] {n + 1, 4});
  }
}
