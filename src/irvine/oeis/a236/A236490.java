package irvine.oeis.a236;

import irvine.oeis.LexicographicBlockScoreArray;
import irvine.oeis.LexicographicBlockScoreArray.Score;

/**
 * A236490 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the difference between each 2X2 subblock maximum and minimum lexicographically nondecreasing columnwise and nonincreasing rowwise.
 * @author Gregory Morse
 */
public class A236490 extends LexicographicBlockScoreArray {

  /** Construct the sequence. */
  public A236490() {
    super(1, 2, 2, 3, Score.RANGE, false, true);
  }
}
