package irvine.oeis.a323;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A323977 Expansion of determinant of 6 X 6 matrix M_{u,v} = q^(maj(u*v^-1)) where u, v in S_3 and maj = MacMahon's major index (cf. A008302).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A323977 extends FiniteSequence {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  private static Polynomial<Z> product(final int[] factors) {
    Polynomial<Z> p = RING.one();
    for (int k = 0; k < factors.length; k += 2) {
      p = RING.multiply(p, RING.pow(RING.oneMinusXToTheN(factors[k]), factors[k + 1]));
    }
    return p;
  }

  protected A323977(final int... factors) {
    super(0, FINITE, product(factors));
  }

  /** Construct the sequence. */
  public A323977() {
    this(2, 3, 3, 4);
  }
}
