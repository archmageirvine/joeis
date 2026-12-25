package irvine.oeis.a128;

import irvine.oeis.triangle.WordPatternOccurrenceTriangle;

/**
 * A128235 Triangle read by rows: T(n,k) is the number of sequences of length n on the alphabet {0,1,2,3}, containing k subsequences 00 (0&lt;=k&lt;=n-1).
 * @author Gregory Morse
 */
public class A128235 extends WordPatternOccurrenceTriangle {

  /** Construct the sequence. */
  public A128235() {
    super(0, 0, 4, n -> Math.max(0, n - 1), "", "00");
  }
}
