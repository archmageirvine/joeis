package irvine.oeis.a201;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A201952 A diagonal of irregular triangle A201949.
 * @author Gregory Morse
 */
public class A201952 extends AbstractSequence {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final int mStart;
  private final int mDiagonal;
  private Polynomial<Z> mProduct = RING.one();
  private int mN;

  protected A201952(final int offset, final int start) {
    super(offset);
    mStart = start;
    mDiagonal = offset;
  }

  /** Construct the sequence. */
  public A201952() {
    this(1, 0);
  }

  @Override
  public Z next() {
    do {
      mProduct = RING.multiply(mProduct, Polynomial.create(1, mStart + mN++, 1));
    } while (mN < mDiagonal);
    return mProduct.coeff(mN - mDiagonal);
  }
}
