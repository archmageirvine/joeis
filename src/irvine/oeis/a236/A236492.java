package irvine.oeis.a236;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236492 Number of (3+1)X(n+1) 0..2 arrays with the difference between each 2X2 subblock maximum and minimum lexicographically nondecreasing columnwise and nonincreasing rowwise.
 * @author Gregory Morse
 */
public class A236492 extends ArraySelector {

  /** Construct the sequence. */
  public A236492() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 3, Score.RANGE, false, true), 1, n -> new int[] {4, n + 1});
  }
}
