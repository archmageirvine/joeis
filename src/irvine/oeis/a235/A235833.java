package irvine.oeis.a235;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;

/**
 * A235833 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the difference of the upper median and minimum value of each 2X2 subblock in lexicographically nondecreasing order columnwise and nonincreasing rowwise.
 * @author Gregory Morse
 */
public class A235833 extends LexicographicBlockScoreArray {

  /** Construct the sequence. */
  public A235833() {
    super(1, 2, 2, 3, Score.UPPER_MINUS_MINIMUM, false, true);
  }
}
