package irvine.oeis.a374;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LeastFourPowerSum;

/**
 * A374803 a(n) is the smallest number which can be represented as the sum of 4 distinct positive fifth powers in exactly n ways, or -1 if no such number exists.
 * @author Georg Fischer
 */
public class A374803 extends LambdaSequence {

  /** Construct the sequence. */
  public A374803() {
    super(1, n -> LeastFourPowerSum.least(k -> k, 5, n));
  }
}
