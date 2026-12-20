package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LeastConsecutiveSum;

/**
 * A360836 a(n) is the least n-gonal pyramidal number that is the sum of two or more consecutive nonzero n-gonal pyramidal numbers in more than one way.
 * @author Georg Fischer
 */
public class A360836 extends LambdaSequence {

  /** Construct the sequence. */
  public A360836() {
    super(2, n -> LeastConsecutiveSum.least(new LambdaSequence(1,
      k -> Z.valueOf(k).multiply(k + 1).multiply(Z.valueOf(k - 1).multiply(n - 2).add(3)).divide(6)), 2, true));
  }
}
