package irvine.oeis.a374;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LeastFourPowerSum;

/**
 * A374804 a(n) is the smallest number which can be represented as the sum of 4 distinct nonzero sixth powers in exactly n ways, or -1 if no such number exists.
 * @author Georg Fischer
 */
public class A374804 extends LambdaSequence {

  /** Construct the sequence. */
  public A374804() {
    super(1, n -> LeastFourPowerSum.least(k -> k, 6, n));
  }
}
