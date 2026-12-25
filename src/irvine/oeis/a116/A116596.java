package irvine.oeis.a116;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A116596 Number of partitions of n having exactly 1 part that appears exactly once.
 * @author Gregory Morse
 */
public class A116596 extends Sequence1 {

  /** Construct the sequence. */
  public A116596() {
    super();
  }

  private final List<Z> mNoSingletons = new ArrayList<>(List.of(Z.ONE));
  private final List<Integer> mWeights = new ArrayList<>(List.of(0));
  private int mN = 0;

  private static int weight(final int k) {
    final int r = k % 6;
    return r <= 1 ? 1 : r == 3 || r == 4 ? -1 : 0;
  }

  @Override
  public Z next() {
    ++mN;
    // The unmarked product is P(x^2)*Q(x^3), with Q counting distinct parts.
    Z unmarked = Z.ZERO;
    for (int k = mN & 1; k <= mN / 3; k += 2) {
      unmarked = unmarked.add(Functions.DISTINCT_PARTITIONS.z(k)
        .multiply(Functions.PARTITIONS.z((mN - 3 * k) / 2)));
    }
    mNoSingletons.add(unmarked);
    // Marking one part multiplies the product by sum_{d>=1} (x^d-x^(3d))/(1+x^(3d)).
    int coefficient = 0;
    for (int d = 1; d <= mN / d; ++d) {
      if (mN % d == 0) {
        coefficient += weight(d);
        final int e = mN / d;
        if (e != d) {
          coefficient += weight(e);
        }
      }
    }
    mWeights.add(coefficient);
    Z count = Z.ZERO;
    for (int k = 1; k <= mN; ++k) {
      final int c = mWeights.get(k);
      if (c != 0) {
        count = count.add(mNoSingletons.get(mN - k).multiply(c));
      }
    }
    return count;
  }
}
