package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LimitedSumOfLikePowersSequence;

/**
 * A350430 a(n) is the smallest n-th power which can be represented as the sum of n distinct positive n-th powers in exactly n ways, or -1 if none exists.
 * @author Georg Fischer
 */
public class A350430 extends LambdaSequence {

  /** Construct the sequence. */
  public A350430() {
    super(1, n -> {
      final int k = Math.toIntExact(n);
      final LimitedSumOfLikePowersSequence sums = new LimitedSumOfLikePowersSequence(k, k, k, true, true);
      while (true) {
        final Z s = sums.next();
        if (s.root(k).pow(k).equals(s)) {
          return s;
        }
      }
    });
  }
}
