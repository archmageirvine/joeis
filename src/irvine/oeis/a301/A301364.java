package irvine.oeis.a301;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A301364 Regular triangle where T(n,k) is the number of enriched p-trees of weight n with k leaves.
 * @author Gregory Morse
 */
public class A301364 extends Sequence1 {

  protected static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final List<Polynomial<Z>> mRows = new ArrayList<>();
  private int mK = 0;

  /** Construct the sequence. */
  public A301364() {
    mRows.add(RING.one());
  }

  /** Count forests by leaves, optionally requiring distinct weights. */
  protected Polynomial<Z> forests(final int n, final int limit, final boolean strict) {
    final List<Polynomial<Z>> counts = new ArrayList<>();
    counts.add(RING.one());
    for (int j = 1; j <= n; ++j) {
      counts.add(RING.zero());
    }
    for (int k = 1; k <= limit; ++k) {
      for (int j = k; j <= n; ++j) {
        final int pos = strict ? n - j + k : j;
        counts.set(pos, RING.add(counts.get(pos), RING.multiply(row(k), counts.get(pos - k))));
      }
    }
    return counts.get(n);
  }

  /** Trees at a given weight, counted by leaves. */
  protected Polynomial<Z> trees(final int n) {
    return RING.add(RING.x(), forests(n, n - 1, false));
  }

  /** Leaf enumerator for an earlier weight. */
  protected Polynomial<Z> row(final int n) {
    return mRows.get(n);
  }

  @Override
  public Z next() {
    if (++mK >= mRows.size()) {
      mRows.add(trees(mRows.size()));
      mK = 1;
    }
    return row(mRows.size() - 1).coeff(mK);
  }
}
