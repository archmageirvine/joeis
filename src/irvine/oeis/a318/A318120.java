package irvine.oeis.a318;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.BlockSizePartitions;

/**
 * A318120 Number of set partitions of {1,...,n} with relatively prime block sizes.
 * @author Gregory Morse
 */
public class A318120 extends LambdaSequence {

  /** Construct the sequence. */
  public A318120() {
    super(0, new A318120.Counter()::count);
  }

  private static final class Counter {
    private final Map<Integer, BlockSizePartitions> mCounts = new HashMap<>();

    private Z count(final long n) {
      if (n == 0) {
        return Z.ONE;
      }
      final int weight = Math.toIntExact(n);
      Z total = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisors()) {
        final int mu = Functions.MOBIUS.i(d);
        if (mu != 0) {
          final Z count = mCounts.computeIfAbsent(d.intValueExact(),
            k -> new BlockSizePartitions(k, Integer.MAX_VALUE, t -> t % k == 0, false)).count(weight);
          total = total.add(count.multiply(mu));
        }
      }
      return total;
    }
  }
}
