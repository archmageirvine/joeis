package irvine.oeis.a132;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A132316 a(n) = [x^n] Product_{i=0..n} (1 + x^(2^i) )^(2^(n-i)).
 * @author Gregory Morse
 */
public class A132316 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final boolean mDyadic;
  private int mN = -1;

  protected A132316(final boolean dyadic) {
    mDyadic = dyadic;
  }

  /** Construct the sequence. */
  public A132316() {
    this(false);
  }

  @Override
  public Z next() {
    ++mN;
    final int degree = mDyadic ? Z.ONE.shiftLeft(mN).intValueExact() : mN;
    Polynomial<Z> f = RING.onePlusXToTheN(1);
    for (int k = 1; k <= mN; ++k) {
      f = RING.multiply(f, f, degree);
      if (k < 31 && (1 << k) <= degree) {
        f = RING.multiply(f, RING.onePlusXToTheN(1 << k), degree);
      }
    }
    return f.coeff(degree);
  }
}
