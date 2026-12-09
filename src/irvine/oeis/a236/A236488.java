package irvine.oeis.a236;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236488 Number of (n+1)X(4+1) 0..2 arrays with the difference between each 2X2 subblock maximum and minimum lexicographically nondecreasing columnwise and nonincreasing rowwise.
 * @author Gregory Morse
 */
public class A236488 extends ArraySelector {

  /** Construct the sequence. */
  public A236488() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 3, Score.RANGE, false, true), 1, n -> new int[] {n + 1, 5});
  }
}
