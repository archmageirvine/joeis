package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;

/**
 * A235784 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the difference of the upper and lower median value of each 2X2 subblock in lexicographically nondecreasing order columnwise and nonincreasing rowwise.
 * @author Gregory Morse
 */
public class A235784 extends LexicographicBlockScoreArray {

  /** Construct the sequence. */
  public A235784() {
    super(1, 2, 2, 3, Score.UPPER_MINUS_LOWER, false, true);
  }
}
