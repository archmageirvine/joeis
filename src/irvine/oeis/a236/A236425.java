package irvine.oeis.a236;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236425 Number of (n+1)X(3+1) 0..2 arrays with the sum of each 2X2 subblock two extreme terms minus its two median terms lexicographically nondecreasing columnwise and nonincreasing rowwise.
 * @author Gregory Morse
 */
public class A236425 extends ArraySelector {

  /** Construct the sequence. */
  public A236425() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 3, Score.EXTREMES_MINUS_MEDIANS, false, true), 1, n -> new int[] {n + 1, 4});
  }
}
