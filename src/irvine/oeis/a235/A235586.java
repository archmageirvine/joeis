package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235586 Number of (n+1)X(3+1) 0..2 arrays with the difference of the upper median and minimum value of each 2X2 subblock in lexicographically nondecreasing order rowwise and columnwise.
 * @author Gregory Morse
 */
public class A235586 extends ArraySelector {

  /** Construct the sequence. */
  public A235586() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 3, Score.UPPER_MINUS_MINIMUM, true, true), 1, n -> new int[] {n + 1, 4});
  }
}
