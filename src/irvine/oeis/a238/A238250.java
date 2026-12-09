package irvine.oeis.a238;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A238250 Number of (n+1)X(3+1) 0..1 arrays with 2X2 subblock sums lexicographically nondecreasing columnwise and rowwise.
 * @author Gregory Morse
 */
public class A238250 extends ArraySelector {

  /** Construct the sequence. */
  public A238250() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 2, Score.SUM, true, true), 1, n -> new int[] {n + 1, 4});
  }
}
