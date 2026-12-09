package irvine.oeis.a205;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205275 Number of (n+1)X4 0..3 arrays with rows and columns of permanents of all 2X2 subblocks lexicographically nondecreasing.
 * @author Gregory Morse
 */
public class A205275 extends ArraySelector {

  /** Construct the sequence. */
  public A205275() {
    super(1, new LexicographicBlockScoreArray(1, 1, 1, 4, Score.PERMANENT, true, true), 1, n -> new int[] {n + 1, 4});
  }
}
