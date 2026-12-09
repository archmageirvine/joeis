package irvine.oeis.a236;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236516 Number of (n+1)X(n+1) 0..1 arrays with the difference of the upper median and minimum value of each 2X2 subblock in lexicographically nondecreasing order columnwise and nonincreasing rowwise.
 * @author Gregory Morse
 */
public class A236516 extends ArraySelector {

  /** Construct the sequence. */
  public A236516() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 2, Score.UPPER_MINUS_MINIMUM, false, true), 1, n -> new int[] {n + 1, n + 1});
  }
}
