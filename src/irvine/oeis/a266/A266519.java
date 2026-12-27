package irvine.oeis.a266;

import java.util.ArrayList;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A266519 E.g.f.: Log( Sum_{n&gt;=0} n^(2*n) * x^n/n! ).
 * @author Gregory Morse
 */
public class A266519 extends Sequence1 {

  private final int mShift;
  private final ArrayList<Z> mValues = new ArrayList<>();
  private final ArrayList<Z> mLog = new ArrayList<>();

  protected A266519(final int shift) {
    mShift = shift;
    mValues.add(Z.ONE);
    mLog.add(Z.ZERO);
  }

  /** Construct the sequence. */
  public A266519() {
    this(0);
  }

  @Override
  public Z next() {
    final int n = mValues.size();
    Z t = Z.valueOf(n + mShift).pow(2L * n);
    mValues.add(t);
    for (int k = 1; k < n; ++k) {
      t = t.subtract(Binomial.binomial(n - 1, k - 1).multiply(mLog.get(k)).multiply(mValues.get(n - k)));
    }
    mLog.add(t);
    return t;
  }
}
