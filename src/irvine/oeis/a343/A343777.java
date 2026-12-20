package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LeastConsecutiveSum;

/**
 * A343777 a(n) is the least integer that can be expressed as the sum of one or more consecutive nonzero n-gonal numbers in exactly n ways.
 * @author Georg Fischer
 */
public class A343777 extends LambdaSequence {

  /** Construct the sequence. */
  public A343777() {
    super(3, n -> LeastConsecutiveSum.least(new LambdaSequence(1,
      k -> Z.valueOf(k).multiply(k - 1).multiply(n - 2).divide2().add(k)), n, false));
  }
}
