package irvine.oeis.a296;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A296170 E.g.f. A(x) satisfies: [x^(n-1)] A(x)^(n^2) = [x^n] A(x)^(n^2) for n&gt;=1.
 * @author Sean A. Irvine
 */
public class A296170 extends AbstractSequence {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A296170(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A296170() {
    super(0);
  }

  protected static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  protected final List<Q> mLog = new ArrayList<>();
  private final List<Z> mScaled = new ArrayList<>();
  private final List<Z[]> mCoefficients = new ArrayList<>();
  protected List<Q> mA = new ArrayList<>();

  {
    mA.add(Q.ONE);
    mLog.add(Q.ZERO);
    mScaled.add(Z.ONE);
    mCoefficients.add(new Z[0]);
  }

  private int mN = -1;

  protected void stepEgf() {
    final int n = mA.size();
    // Put B = log(A) and C = exp(n^2 B), storing c[k] = k! [x^k] C.
    // From C' = n^2 B' C, row k of mCoefficients contains
    // binomial(k-1,i-1) i! [x^i] B, for 1 <= i <= k.
    final Z[] row = new Z[n + 1];
    for (int i = 1; i < n; ++i) {
      row[i] = mCoefficients.get(n - 1)[i].multiply(n - 1).divide(n - i);
    }
    mCoefficients.add(row);
    final Z[] c = new Z[n];
    c[0] = Z.ONE;
    for (int k = 1; k <= n; ++k) {
      final Z[] coeff = mCoefficients.get(k);
      Z sum = Z.ZERO;
      for (int i = 1; i < k; ++i) {
        sum = sum.add(coeff[i].multiply(c[k - i]));
      }
      if (k < n) {
        c[k] = sum.add(coeff[k]).multiply((long) n * n);
      } else {
        // The defining equality c[n] = n c[n-1] determines the new coefficient.
        row[n] = c[n - 1].divide(n).subtract(sum);
      }
    }
    mLog.add(new Q(row[n], Functions.FACTORIAL.z(n)));
    // A' = B' A gives the exponential coefficients with the same row.
    Z a = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      a = a.add(mScaled.get(n - k).multiply(row[k]));
    }
    mScaled.add(a);
    mA.add(new Q(a, Functions.FACTORIAL.z(n)));
  }

  @Override
  public Z next() {
    stepEgf();
    return mScaled.get(++mN);
  }
}
