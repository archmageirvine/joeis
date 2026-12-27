package irvine.oeis.a188;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.partition.IntegerPartition;
import irvine.math.partition.PartitionUtils;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.WeighTransformSequence;

/**
 * A188445 T(n,k) is the number of (n*k) X k binary arrays with nonzero rows in decreasing order and n ones in every column.
 * @author Sean A. Irvine
 */
public class A188445 extends Sequence1 {

  // After Andrew Howroyd

  protected static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  protected static final Polynomial<Q> CMX = Polynomial.create(Q.ONE, Q.NEG_ONE);
  private int mN = 0;
  private int mM = 0;

  protected boolean isMaxPart(final int[] p, final int max) {
    for (final int v : p) {
      if (v > max) {
        return false;
      }
    }
    return true;
  }

  protected Q d(final int[] p, final int n, final int k) {
    final int[] c = new int[n + 1];
    IntegerPartition.toCountForm(p, c);
    final WeighTransformSequence w = new WeighTransformSequence(new FiniteSequence(c));
    for (int j = 0; j < n; ++j) {
      w.next();
    }
    final Z t = w.next().pow(k);
    return new Q(t, PartitionUtils.per(c));
  }

  private final Map<Object, Z> mCache = new HashMap<>();
  private Z[] mSmall = new Z[0];
  private int mBits = 0;

  // A histogram of the positive column sums. Use a stars-and-bars key
  // whenever it fits in a machine word.
  private long key(final int[] h) {
    long mask = 0;
    int pos = 0;
    for (int i = 1; i < h.length; ++i) {
      if (h[i] != 0) {
        if ((long) pos + i + h[i] > Long.SIZE) {
          return -1;
        }
        mask |= ((1L << h[i]) - 1) << (pos + i);
        pos += h[i];
      }
    }
    return mask >>> 1;
  }

  // Distinct nonempty rows have g.f. F = Product_S (1 + y * Product_{i in S} x_i).
  // Take the logarithmic derivative with respect to a column of minimum
  // positive degree p. Sum over rows containing that column, grouping
  // the other columns by degree. Column order does not affect a coefficient.
  private Z count(final int[] h) {
    final long mask = key(h);
    final boolean small = mask >= 0 && mask < mSmall.length;
    final Object key = small ? null : mask < 0 ? Arrays.toString(h) : mask;
    final Z prev = small ? mSmall[(int) mask] : mCache.get(key);
    if (prev != null) {
      return prev;
    }
    int p = 1;
    while (p < h.length && h[p] == 0) {
      ++p;
    }
    if (p == h.length) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    final int[] reduced = h.clone();
    --reduced[p];
    for (int j = 1; j <= p; ++j) {
      ++reduced[p - j];
      final Z term = subsets(h, reduced, p, p, j).shiftLeft((long) mBits * j);
      sum = (j & 1) == 0 ? sum.subtract(term) : sum.add(term);
      --reduced[p - j];
    }
    final Z result = sum.divide(p);
    if (small) {
      mSmall[(int) mask] = result;
    } else {
      mCache.put(key, result);
    }
    return result;
  }

  private Z subsets(final int[] h, final int[] reduced, final int from, final int p, final int j) {
    int pos = from;
    while (pos < h.length && h[pos] == (pos == p ? 1 : 0)) {
      ++pos;
    }
    if (pos == h.length) {
      return count(reduced);
    }
    final int m = h[pos] - (pos == p ? 1 : 0);
    Z sum = subsets(h, reduced, pos + 1, p, j);
    for (int r = 1; r <= m; ++r) {
      --reduced[pos];
      ++reduced[pos - j];
      final Z term = subsets(h, reduced, pos + 1, p, j);
      sum = sum.add(r == m ? term : term.multiply(Binomial.binomial(m, r)));
    }
    reduced[pos] += m;
    reduced[pos - j] -= m;
    return sum;
  }

  protected Z t(final int n, final int k) {
    if (n == 0 || k == 0) {
      return Z.ONE;
    }
    if (k < Integer.SIZE && n > (1 << (k - 1))) {
      return Z.ZERO;
    }
    if (mBits != 0) {
      clear(0);
    }
    return encoded(n, k);
  }

  private Z encoded(final int n, final int k) {
    // Store dense masks directly, using a sparse map for larger profiles.
    final int size = 1 << Math.min(20, n + k);
    if (size > mSmall.length) {
      mSmall = Arrays.copyOf(mSmall, size);
    }
    final int[] h = new int[n + 1];
    h[n] = k;
    return count(h);
  }

  private void clear(final int bits) {
    mBits = bits;
    mCache.clear();
    Arrays.fill(mSmall, null);
  }

  // With ordered rows, retain the marker y by Kronecker substitution
  // and multiply [y^r] by r!. At most k rows are singletons, so 2r <= nk+k.
  // For r rows each column has at most binomial(r,min(n,floor(r/2)))
  // choices. Divide by r! since all rows are different. This bounds
  // each coefficient also for every smaller column profile.
  protected Z ordered(final int n, final int k) {
    if (k < Integer.SIZE && n > (1 << (k - 1))) {
      return Z.ZERO;
    }
    int bits = 1;
    for (int r = 1; r <= k * (n + 1) / 2; ++r) {
      final Z bound = Binomial.binomial(r, Math.min(n, r / 2)).pow(k).divide(Functions.FACTORIAL.z(r));
      bits = Math.max(bits, bound.bitLength());
    }
    if (mBits < bits) {
      clear(Math.max(192, bits + bits / 2));
    }
    final Z mask = Z.ONE.shiftLeft(mBits).subtract(1);
    Z value = encoded(n, k);
    Z result = Z.ZERO;
    for (int r = 0; !value.isZero(); ++r) {
      result = result.add(value.and(mask).multiply(Functions.FACTORIAL.z(r)));
      value = value.shiftRight(mBits);
    }
    return result;
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 1;
    }
    return t(mM, mN + 1 - mM);
  }
}
