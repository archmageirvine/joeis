package irvine.oeis.a306;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorPairFunctions;

/**
 * A306352 a(n) is the least k &gt;= 0 such that all the positive divisors of n have a distinct value under the mapping d -&gt; d AND k (where AND denotes the bitwise AND operator).
 * @author Gregory Morse
 */
public class A306352 extends LambdaSequence {

  /** Construct the sequence. */
  public A306352() {
    super(1, n -> DivisorPairFunctions.separatingMask(n));
  }
}
