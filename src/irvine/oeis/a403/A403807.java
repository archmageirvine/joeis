package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.HashSet;

import irvine.math.group.IntegerField;
import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.CyclotomicPolynomials;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403807 Number of distinct Laplacian eigenvalues of the 3-dimensional torus grid graph C_n X C_n X C_n.
 * @author Sean A. Irvine
 */
public class A403807 extends Sequence1 {

  private static final PolynomialRingField<Z> RING = new PolynomialRingField<>(IntegerField.SINGLETON);
  private int mN = 0;

  @Override
  public Z next() {
    final Polynomial<Z> cp = CyclotomicPolynomials.cyclotomic(++mN);
    final ArrayList<Polynomial<Z>> c = new ArrayList<>();
    for (int k = 0; k <= mN / 2; ++k) {
      final Polynomial<Z> t = RING.add(RING.monomial(Z.ONE, k), RING.monomial(Z.ONE, mN - k));
      c.add(RING.mod(t, cp));
    }
    final HashSet<Polynomial<Z>> set = new HashSet<>();
    for (final Polynomial<Z> ci : c) {
      for (final Polynomial<Z> cj : c) {
        for (final Polynomial<Z> ck : c) {
          final Polynomial<Z> sum = RING.add(ci, cj, ck);
          set.add(sum);
          if (ck == cj) {
            break;
          }
        }
        if (cj == ci) {
          break;
        }
      }
    }
    return Z.valueOf(set.size());
  }
}
