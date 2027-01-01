package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A363000 a(n) = numerator(R(n, n, 1)), where R are the rational polynomials R(n, k, x) =  Sum_{u=0..k} ( Sum_{j=0..u} x^j * binomial(u, j) * (j + 1)^n ) / (u + 1).
 * @author Gregory Morse
 */
public class A363000 extends Sequence0 {

  private final boolean mNumerator;
  private final boolean mSum;
  private final int mStep;
  private int mN;

  protected A363000(final boolean numerator, final boolean sum, final int step, final int start) {
    mNumerator = numerator;
    mSum = sum;
    mStep = step;
    mN = start - step;
  }

  /** Construct the sequence. */
  public A363000() {
    this(true, false, 1, 0);
  }

  @Override
  public Z next() {
    mN += mStep;
    Q result = Q.ZERO;
    for (int u = 0; u <= mN; ++u) {
      Z sum = Z.ZERO;
      for (int j = 0; j <= u; ++j) {
        sum = sum.add(Functions.BINOMIAL.z(u, j).multiply(Z.valueOf(j + 1).pow(mN)));
      }
      result = result.add(new Q(sum.multiply(mSum ? mN - u + 1 : 1), u + 1));
    }
    assert !mSum || result.isInteger();
    return mNumerator ? result.num() : result.den();
  }
}
