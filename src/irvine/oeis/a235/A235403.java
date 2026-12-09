package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235403 Number of (n+1)X(2+1) 0..2 arrays with 2X2 subblock sums lexicographically nondecreasing columnwise and rowwise.
 * @author Gregory Morse
 */
public class A235403 extends ArraySelector {

  /** Construct the sequence. */
  public A235403() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 3, Score.SUM, true, true), 1, n -> new int[] {n + 1, 3});
  }
}
