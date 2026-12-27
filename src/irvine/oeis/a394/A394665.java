package irvine.oeis.a394;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.DistinctRoots;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A394665 a(n) is the number of distinct nonzero eigenvalues of the n X n matrix M with M(i,j) = 1 if |i-j| &lt;= 3 and M(i,j) = 0 otherwise.
 * @author Sean A. Irvine
 */
public class A394665 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final List<List<Polynomial<Z>>> mRows = new ArrayList<>();

  /** Construct the sequence. */
  public A394665() {
    // The three missing entries to the left of the eigenvector vanish.
    for (int i = 0; i < 6; ++i) {
      final List<Polynomial<Z>> row = new ArrayList<>();
      for (int j = 0; j < 3; ++j) {
        row.add(i == j + 3 ? RING.one() : RING.zero());
      }
      mRows.add(row);
    }
  }

  private Polynomial<Z> minor(final int a, final int b) {
    final List<Polynomial<Z>> u = mRows.get(4);
    final List<Polynomial<Z>> v = mRows.get(5);
    return RING.subtract(RING.multiply(u.get(a), v.get(b)), RING.multiply(u.get(b), v.get(a)));
  }

  @Override
  public Z next() {
    // From M v = x v, express v(i+3) in terms of the first three entries.
    final List<Polynomial<Z>> next = new ArrayList<>();
    for (int j = 0; j < 3; ++j) {
      Polynomial<Z> t = mRows.get(3).get(j).shift(1);
      for (final List<Polynomial<Z>> row : mRows) {
        t = RING.subtract(t, row.get(j));
      }
      next.add(t);
    }
    mRows.remove(0);
    mRows.add(next);
    // The three entries just beyond the right boundary must vanish too.
    Polynomial<Z> det = RING.zero();
    for (int i = 0; i < 3; ++i) {
      det = RING.add(det, RING.multiply(mRows.get(3).get(i), minor((i + 1) % 3, (i + 2) % 3)));
    }
    return Z.valueOf(DistinctRoots.count(RING.abs(RING.stripZeroRoots(det))));
  }
}
