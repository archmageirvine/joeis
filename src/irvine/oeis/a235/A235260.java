package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235260 Number of (n+1)X(3+1) 0..3 arrays with 2X2 subblock sums lexicographically nondecreasing columnwise and rowwise.
 * @author Gregory Morse
 */
public class A235260 extends ArraySelector {

  /** Construct the sequence. */
  public A235260() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 4, Score.SUM, true, true), 1, n -> new int[] {n + 1, 4});
  }
}
