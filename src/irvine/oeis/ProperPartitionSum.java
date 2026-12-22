package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Sums a recursively defined part weight over proper partitions.
 * @author Gregory Morse
 */
public class ProperPartitionSum extends Sequence1 {

  private final boolean mStrict;
  private final List<Z> mValues = new ArrayList<>();
  private final List<Z> mMarked = new ArrayList<>();
  private boolean mFirst = true;

  /**
   * Construct the additive recurrence with initial value one.
   * @param strict whether each partition must have distinct parts
   */
  protected ProperPartitionSum(final boolean strict) {
    mStrict = strict;
    mValues.add(Z.ZERO);
    mValues.add(Z.ONE);
    mMarked.add(Z.ZERO);
    mMarked.add(Z.ONE);
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ONE;
    }
    final int n = mValues.size();
    // The marker series is sum_d a(d)*x^d/(1 +/- x^d).
    // Omit the singleton partition by excluding the as yet unknown weight a(n).
    final Z proper = Integers.SINGLETON.sumdiv(n, d -> {
      if (d == n) {
        return Z.ZERO;
      }
      final Z value = mValues.get(Math.toIntExact(d));
      return mStrict && ((n / d) & 1) == 0 ? value.negate() : value;
    });
    Z value = proper;
    for (int j = 1; j < n; ++j) {
      final Z partitions = mStrict ? Functions.DISTINCT_PARTITIONS.z(n - j) : Functions.PARTITIONS.z(n - j);
      value = value.add(partitions.multiply(mMarked.get(j)));
    }
    mValues.add(value);
    mMarked.add(proper.add(value));
    return value;
  }
}
