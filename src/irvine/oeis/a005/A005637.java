package irvine.oeis.a005;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A005637 Number of n-node graphs without nodes of degree 2.
 * @author Gregory Morse
 */
public class A005637 extends Sequence0 {

  private final boolean mMinThree;
  private int mN = -1;

  protected A005637(final boolean minThree) {
    mMinThree = minThree;
  }

  /** Construct the sequence. */
  public A005637() {
    this(false);
  }

  private int fixed(final int[] p, final int d) {
    int count = 0;
    for (final int j : p) {
      if (d % j == 0) {
        count += j;
      }
    }
    return count;
  }

  // Inclusion-exclusion marks cycles of vertices of forbidden degree.
  // Their induced graph consists of paths and cycles. For a component
  // orbit of length d, its return map acts on the unmarked vertices by
  // the d-th power of p. Each marked vertex cycle contributes a minus sign.
  private Z marked(final int[] p, final int n) {
    final long[] log = new long[n + 1];
    for (int d = 1; d <= n; ++d) {
      final long f = fixed(p, d);
      final long g = fixed(p, 2 * d);
      // A single marked vertex chooses an invariant pair of neighbors,
      // or optionally a singleton or the empty set.
      log[d] -= (f * (f - 1) + g - f) / 2 + (mMinThree ? f + 1 : 0);
      final long ends = f + (mMinThree ? 1 : 0);
      final long reversed = g + (mMinThree ? 1 : 0);
      for (int k = 2; k * d <= n; ++k) {
        // Average over the identity and reversal of a k-vertex path.
        final long paths = (((k & 1) == 0 ? 1 : -1) * ends * ends + (((k + 1) & 2) == 0 ? reversed : -reversed)) / 2;
        // The signed dihedral average for cycles vanishes except at k = 1 mod 4.
        log[k * d] += k * (paths - ((k & 3) == 1 ? 1 : 0));
      }
    }
    // log holds coefficients of x times the logarithmic derivative.
    final Z[] a = new Z[n + 1];
    a[0] = Z.ONE;
    for (int k = 1; k <= n; ++k) {
      Z sum = Z.ZERO;
      for (int j = 1; j <= k; ++j) {
        sum = sum.add(a[k - j].multiply(log[j]));
      }
      a[k] = sum.divide(k);
    }
    return a[n];
  }

  private int edgeOrbits(final int[] p) {
    int count = 0;
    for (int i = 0; i < p.length; ++i) {
      count += p[i] / 2;
      for (int j = 0; j < i; ++j) {
        count += Functions.GCD.i(p[i], p[j]);
      }
    }
    return count;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return mMinThree ? Z.ZERO : Z.ONE;
    }
    Z total = marked(new int[0], mN);
    for (int m = 1; m <= mN; ++m) {
      final IntegerPartition part = new IntegerPartition(m);
      int[] p;
      Z sum = Z.ZERO;
      while ((p = part.next()) != null) {
        sum = sum.add(marked(p, mN - m).multiply(IntegerPartition.permCount(p)).shiftLeft(edgeOrbits(p)));
      }
      total = total.multiply(m).add(sum);
    }
    return total.divide(Functions.FACTORIAL.z(mN));
  }
}
