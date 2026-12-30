package irvine.oeis.a290;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A290694 Triangle read by rows, numerators of coefficients (in rising powers) of rational polynomials P(n, x) such that Integral_{x=0..1} P'(n, x) = Bernoulli(n, 1).
 * @author Gregory Morse
 */
public class A290694 extends BaseTriangle {

  private final boolean mSquare;
  private final boolean mNumerator;

  protected A290694(final boolean square, final boolean numerator) {
    super(0, 0, 0, n -> (square ? 2 * n : n) + 2);
    mSquare = square;
    mNumerator = numerator;
  }

  /** Construct the sequence. */
  public A290694() {
    this(false, true);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (k == 0) {
      return mNumerator ? Z.ZERO : Z.ONE;
    }
    final Q c = new Q(mSquare ? A290696.squareCoefficient(n, k - 1) : A290696.coefficient(n, k - 1), k);
    return mNumerator ? c.num() : c.den();
  }
}
