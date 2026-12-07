package irvine.oeis.a320;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A320638 Triangle T(n,k) read by rows: the number of partitions of n into k parts which are divisors of n.
 * @author Gregory Morse
 */
public class A320638 extends Triangle {
  private int mTotal;
  private Z[] mCounts;

  /** Construct the sequence. */
  public A320638() {
    super(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    final int total = n + 1;
    if (total != mTotal) {
      final Z[][] counts = new Z[total + 1][];
      for (int i = 0; i <= total; ++i) {
        counts[i] = new Z[i + 1];
        Arrays.fill(counts[i], Z.ZERO);
        counts[i][i] = Z.ONE; // Initially only the divisor 1 is allowed.
      }
      for (final Z divisor : Jaguar.factor(total).divisorsSorted()) {
        final int d = divisor.intValueExact();
        if (d > 1) {
          for (int j = d; j <= total; ++j) {
            for (int length = 1; length <= j - d + 1; ++length) {
              counts[j][length] = counts[j][length].add(counts[j - d][length - 1]);
            }
          }
        }
      }
      mTotal = total;
      mCounts = counts[total];
    }
    return mCounts[k + 1];
  }
}
