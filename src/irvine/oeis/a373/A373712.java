package irvine.oeis.a373;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryDigitTransform;

/**
 * A373712 a(n) is the least m &gt;= 0 with the same number of ternary digits as n such that for some permutation p of 0..2, applying p to the ternary digits of n yields the ternary digits of m.
 * @author Gregory Morse
 */
public class A373712 extends LambdaSequence {

  /** Construct the sequence. */
  public A373712() {
    super(0, n -> TernaryDigitTransform.leastRelabeling(n, 3));
  }
}
