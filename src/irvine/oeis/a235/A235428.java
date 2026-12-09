package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235428 Number of (n+1)X(3+1) 0..3 arrays with the difference between each 2X2 subblock maximum and minimum lexicographically nondecreasing rowwise and columnwise.
 * @author Gregory Morse
 */
public class A235428 extends ArraySelector {

  /** Construct the sequence. */
  public A235428() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 4, Score.RANGE, true, true), 1, n -> new int[] {n + 1, 4});
  }
}
