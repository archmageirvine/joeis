package irvine.oeis.a162;

import java.util.Collections;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A162500 Expansion of the polynomial (1-x^3) * (1-x^6) * (1-x^9) / (1-x)^3.
 * @author Georg Fischer
 */
public class A162500 extends GeneratingFunctionSequence {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  private static Z[][] build(final int pow) {
    Polynomial<Z> prod = RING.one();
    for (int k = 1; k <= pow; ++k) {
      prod = RING.multiply(prod, RING.create(Collections.nCopies(3 * k, Z.ONE)));
    }
    return new Z[][] {prod.toArray(new Z[0]), {Z.ONE}};
  }

  /** Construct the sequence. */
  public A162500() {
    this(3);
  }

  /**
   * Generic constructor with parameter
   * @param pow power of the dividend
   */
  public A162500(final int pow) {
    super(build(pow));
  }
}
