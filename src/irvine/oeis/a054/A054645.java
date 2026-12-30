package irvine.oeis.a054;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A054645 Triangle T(n,k) of asymmetric n X n binary matrices with k=0..n^2 ones under action of dihedral group of the square D_4.
 * @author Gregory Morse
 */
public class A054645 extends AbstractSequence {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN = 2;
  private int mK = 4;
  private Polynomial<Z> mRow;

  /** Construct the sequence. */
  public A054645() {
    super(3);
  }

  private Polynomial<Z> fixed(final int singles, final int pairs) {
    final int quads = (mN * mN - singles - 2 * pairs) / 4;
    return RING.multiply(RING.multiply(RING.pow(RING.onePlusXToTheN(1), singles),
      RING.pow(RING.onePlusXToTheN(2), pairs)), RING.pow(RING.onePlusXToTheN(4), quads));
  }

  private void step() {
    final int n = ++mN;
    final int odd = n & 1;
    // Subgroup Moebius inversion: subtract the five involutions,
    // then add twice the fixed sets of each Klein four subgroup.
    final Polynomial<Z> halfTurn = fixed(odd, n * n / 2);
    final Polynomial<Z> diagonal = fixed(n, n * (n - 1) / 2);
    final Polynomial<Z> axis = odd == 0 ? halfTurn : diagonal;
    final Polynomial<Z> klein = fixed(odd, n - odd);
    final Polynomial<Z> other = odd == 0 ? fixed(0, 0) : klein;
    mRow = RING.subtract(fixed(n * n, 0), halfTurn);
    mRow = RING.add(mRow, RING.multiply(RING.subtract(RING.add(klein, other), RING.add(axis, diagonal)), Z.TWO));
  }

  @Override
  public Z next() {
    if (++mK > mN * mN) {
      step();
      mK = 0;
    }
    return mRow.coeff(mK).divide(8);
  }
}
