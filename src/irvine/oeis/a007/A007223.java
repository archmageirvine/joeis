package irvine.oeis.a007;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunction2Sequence;

/**
 * A007223 Number of distinct perforation patterns for deriving (v,b) = (n+2,n) punctured convolutional codes from (2,1).
 * @author Sean A. Irvine
 */
public class A007223 extends MemoryFunction2Sequence<Integer, Polynomial<Z>> {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A007223(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A007223() {
    super(2);
  }

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN = 1;

  @Override
  protected Polynomial<Z> compute(final Integer b, final Integer v) {
    Polynomial<Z> p = RING.zero();
    for (final Z dd : Jaguar.factor(b).divisors()) {
      final int d = dd.intValue();
      p = RING.add(p, RING.multiply(RING.pow(RING.onePlusXToTheN(d), (long) v * b / d), Functions.PHI.z(dd)));
    }
    return SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(p, Z.valueOf(b)), p.degree());
  }

  @Override
  public Z next() {
    return get(++mN, 2).coeff(mN + 2);
  }
}
