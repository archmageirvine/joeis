package irvine.oeis.a273;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A273196 a(n) = numerator of T(n, 2) with T(n, m) = Sum_{k=0..n}( 1/(m*k+1) * Sum_{j=0..m*k} (-1)^j*C(k,j)*j^(m*n) ).
 * @author Gregory Morse
 */
public class A273196 extends Sequence0 {

  private final boolean mNumerator;
  private int mN = -1;

  protected A273196(final boolean numerator) {
    mNumerator = numerator;
  }

  /** Construct the sequence. */
  public A273196() {
    this(true);
  }

  @Override
  public Z next() {
    ++mN;
    Q sum = Q.ZERO;
    for (int k = 0; k <= mN; ++k) {
      final Z t = Functions.STIRLING2.z(2L * mN, k).multiply(Functions.FACTORIAL.z(k));
      sum = sum.signedAdd((k & 1) == 0, new Q(t, 2L * k + 1));
    }
    return mNumerator ? sum.num() : sum.den();
  }
}
