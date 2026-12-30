package irvine.oeis.a006;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.a342.A342984;

/**
 * A006435 Number of tree-rooted toroidal maps with 3 faces and n vertices and without separating loops or isthmuses.
 * @author Gregory Morse
 */
public class A006435 extends A342984 {

  private final int mChords;
  private final Polynomial<Z> mExcluded;
  private int mN = -1;

  protected A006435(final int offset, final int faces, final Polynomial<Z> excluded) {
    setOffset(offset);
    mChords = faces + 1;
    mExcluded = excluded;
  }

  private Polynomial<Polynomial<Z>> reciprocal(final Polynomial<Polynomial<Z>> p, final int n) {
    final Polynomial<Polynomial<Z>> res = XRING.empty();
    res.add(YRING.one());
    for (int k = 1; k <= n; ++k) {
      res.add(YRING.negate(XRING.multiply(p, res, k).coeff(k)));
    }
    return res;
  }

  /** Construct the sequence. */
  public A006435() {
    this(1, 3, YRING.onePlusXToTheN(1));
  }

  @Override
  public Z next() {
    final int n = ++mN + mChords;
    // x marks edges and y marks non-tree chords. Interleave a plane
    // tree with a chord diagram. The genus-one pairing count on j
    // chords is Catalan(j) * (j-1) * j * (j+1) / 12.
    final Polynomial<Polynomial<Z>> planar = XRING.empty();
    final Polynomial<Polynomial<Z>> torus = XRING.empty();
    for (int k = 0; k <= n; ++k) {
      final Polynomial<Z> p = YRING.empty();
      final Polynomial<Z> q = YRING.empty();
      for (int j = 0; j <= Math.min(k, mChords); ++j) {
        final Z a = t(k, j);
        p.add(a);
        q.add(a.multiply((j - 1L) * j * (j + 1)).divide(12));
      }
      planar.add(p);
      torus.add(q);
    }
    // Linearize the block substitution F(x) = G(x F(x)^2) in
    // genus one. Lagrange inversion gives [x^n] torus / planar^(2n)
    // for a single block. When reassembling without the one-edge
    // blocks xL, the multiplier instead becomes (1 - xL planar)^(2n).
    final Polynomial<Polynomial<Z>> factor = mExcluded == null
      ? reciprocal(planar, n)
      : XRING.subtract(XRING.one(), XRING.multiply(planar, XRING.monomial(mExcluded, 1), n));
    return XRING.multiply(torus, XRING.pow(factor, 2L * n, n), n).coeff(n).coeff(mChords);
  }
}
