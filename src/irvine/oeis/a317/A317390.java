package irvine.oeis.a317;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.recur.PrimeNestCounts;
import irvine.oeis.triangle.UpperLeftTriangle;
import irvine.util.array.DynamicIntArray;

/**
 * A317390 A(n,k) is the n-th positive integer that has exactly k representations of the form 1 + p1 * (1 + p2* ... * (1 + p_j)...), where [p1, ..., p_j] is a (possibly empty) list of distinct primes; square array A(n,k), n&gt;=1, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A317390 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A317390() {
    super(1, 1, 0, -1);
  }

  private final PrimeNestCounts mCounts = new PrimeNestCounts();
  private final Map<Integer, DynamicIntArray> mColumns = new HashMap<>();
  private int mN = 0;

  @Override
  public Z matrixElement(final int n, final int k) {
    final DynamicIntArray result = mColumns.computeIfAbsent(k, t -> new DynamicIntArray());
    while (result.length() < n) {
      final int count = mCounts.count(++mN).intValueExact();
      final DynamicIntArray col = mColumns.computeIfAbsent(count, t -> new DynamicIntArray());
      col.set(col.length(), mN);
    }
    return Z.valueOf(result.get(n - 1));
  }
}
