package irvine.oeis.a362;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LeastConsecutiveSum;
import irvine.oeis.a001.A001597;

/**
 * A362428 a(n) is the least positive integer that can be expressed as the sum of one or more consecutive perfect powers (A001597) in exactly n ways, or -1 if no such integer exists.
 * @author Georg Fischer
 */
public class A362428 extends LambdaSequence {

  /** Construct the sequence. */
  public A362428() {
    super(1, n -> LeastConsecutiveSum.least(new A001597(), n, false));
  }
}
