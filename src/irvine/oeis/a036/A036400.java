package irvine.oeis.a036;

import irvine.math.group.PolynomialRing;
import irvine.math.lattice.AbstractLattice;
import irvine.math.lattice.Hunter;
import irvine.math.lattice.Lattice;
import irvine.math.lattice.Lattices;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A036400 Coefficients of cluster series for site percolation problem on f.c.c. lattice with 1st, 2nd and 3rd neighbor bonds.
 * @author Georg Fischer
 */
public class A036400 extends Sequence0 {

  private static final Lattice LATTICE = new AbstractLattice() {
    private final long[] mSteps = new long[42];
    {
      int i = 0;
      for (int x = -2; x <= 2; ++x) {
        for (int y = -2; y <= 2; ++y) {
          for (int z = -2; z <= 2; ++z) {
            final int d = x * x + y * y + z * z;
            if (d == 2 || d == 4 || d == 6) {
              mSteps[i++] = toPoint(x, y, z) - origin();
            }
          }
        }
      }
    }

    @Override
    public int dimension() {
      return 3;
    }

    @Override
    public long origin() {
      return Lattices.Z3.origin();
    }

    @Override
    public long ordinate(final long point, final int k) {
      return Lattices.Z3.ordinate(point, k);
    }

    @Override
    public long toPoint(final long... coordinates) {
      return Lattices.Z3.toPoint(coordinates);
    }

    @Override
    public int neighbourCount(final long point) {
      return mSteps.length;
    }

    @Override
    public long neighbour(final long point, final int k) {
      return point + mSteps[k];
    }

    @Override
    public long distanceBound(final long point) {
      return (Lattices.FCC.distanceBound(point) + 1) / 2;
    }
  };

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private Polynomial<Z> mSeries = RING.zero();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    final long[] counts = new long[mN * LATTICE.neighbourCount(LATTICE.origin()) + 1];
    final Hunter hunter = new Hunter(LATTICE, true);
    hunter.setKeeper((animal, forbidden) -> ++counts[animal.perimeterSize(LATTICE)]);
    hunter.count(mN);
    // Each fixed animal with perimeter t contributes n^2 p^(n-1) (1-p)^t.
    final Polynomial<Z> perimeter = RING.substitute(Polynomial.create(counts), RING.oneMinusXToTheN(1));
    mSeries = RING.add(mSeries, RING.multiply(perimeter, Z.valueOf(mN).square()).shift(mN - 1));
    return mSeries.coeff(mN - 1);
  }
}
