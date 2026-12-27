package irvine.oeis.a055;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.Sequence;
import irvine.oeis.a008.A008284;

/**
 * A055888 Invert transform of partition triangle A008284.
 * @author Sean A. Irvine
 */
public class A055888 extends Sequence1 {

  private static final PolynomialRing<Z> RING_Y = new PolynomialRing<>("y", Integers.SINGLETON);
  private static final PolynomialRing<Polynomial<Z>> RING = new PolynomialRing<>(RING_Y);
  private final Sequence mSeq;
  private final Polynomial<Polynomial<Z>> mA = RING.empty(); // 2-d g.f. to be inverted
  {
    mA.add(Polynomial.create(1));
  }
  private final Polynomial<Polynomial<Z>> mGf = RING.empty(); // INVERT transform of mA
  private int mN = -1;
  private int mM = 0;

  protected A055888(final Sequence under) {
    mSeq = under;
    mGf.add(RING_Y.one());
  }

  /** Construct the sequence. */
  public A055888() {
    this(new A008284());
    next();
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 1;
      // Update 2-d polynomial of underlying triangle
      final Polynomial<Z> row = RING_Y.empty();
      row.add(Z.ZERO);
      for (int k = 0; k <= mN; ++k) {
        row.add(mSeq.next().negate());
      }
      mA.add(row);
      if (mN > 0) {
        Polynomial<Z> t = RING_Y.zero();
        for (int j = 1; j <= mN; ++j) {
          t = RING_Y.subtract(t, RING_Y.multiply(mA.coeff(j), mGf.coeff(mN - j)));
        }
        mGf.add(t);
      }
    }
    return mGf.coeff(mN).coeff(mM);
  }
}
