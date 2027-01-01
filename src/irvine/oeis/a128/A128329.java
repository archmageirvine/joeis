package irvine.oeis.a128;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a030.A030266;

/**
 * A128329 Main diagonal of table A128325.
 * @author Gregory Morse
 */
public class A128329 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final A030266 mSeq = new A030266();
  private Polynomial<Z> mA = RING.zero();
  private int mN = -1;

  /** Construct the sequence. */
  public A128329() {
    mSeq.next();
  }

  @Override
  public Z next() {
    ++mN;
    mA = RING.add(mA, RING.monomial(mSeq.next(), mN));
    final Polynomial<Z> f = mA.shift(1);
    Polynomial<Z> g = mA;
    for (int k = 0; k < mN; ++k) {
      g = RING.substitute(g, f, mN);
    }
    return g.coeff(mN);
  }
}
