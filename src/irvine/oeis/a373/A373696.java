package irvine.oeis.a373;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryDigitTransform;

/**
 * A373696 a(n) is the least m &gt;= 0 with the same number of digits as n such that for some permutation p of 0..9, applying p to the digits of n yields the digits of m.
 * @author Gregory Morse
 */
public class A373696 extends LambdaSequence {

  /** Construct the sequence. */
  public A373696() {
    super(0, n -> TernaryDigitTransform.leastRelabeling(n, 10));
  }
}
