package irvine.oeis.a329;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A329429 Irregular triangular array, read by rows: row n shows the coefficients of the polynomial p(n,x) defined in Comments.
 * @author Gregory Morse
 */
public class A329429 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final int mPower;
  private final Z mScale;
  private final Polynomial<Z> mConstant;
  private Polynomial<Z> mRow = RING.one();
  private int mK = -1;

  protected A329429(final int power, final int scale, final int constant) {
    mPower = power;
    mScale = Z.valueOf(scale);
    mConstant = Polynomial.create(constant);
  }

  /** Construct the sequence. */
  public A329429() {
    this(2, 1, 1);
  }

  @Override
  public Z next() {
    if (++mK > mRow.degree()) {
      final Polynomial<Z> p = mRow.degree() == 0 ? RING.x() : RING.pow(mRow, mPower);
      mRow = RING.add(RING.multiply(p, mScale), mConstant);
      mK = 0;
    }
    return mRow.coeff(mK);
  }
}
