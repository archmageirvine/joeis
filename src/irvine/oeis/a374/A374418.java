package irvine.oeis.a374;

import irvine.oeis.LambdaSequence;
import irvine.oeis.LimitedSumOfLikePowersSequence;

/**
 * A374418 a(n) is the smallest number which can be represented as the sum of 2 distinct positive n-th powers in exactly 3 ways, or -1 if no such number exists.
 * @author Georg Fischer
 */
public class A374418 extends LambdaSequence {

  /** Construct the sequence. */
  public A374418() {
    super(1, n -> new LimitedSumOfLikePowersSequence(Math.toIntExact(n), 2, 3, true, true).next());
  }
}
