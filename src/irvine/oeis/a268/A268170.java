package irvine.oeis.a268;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A268170 E.g.f. A(x) satisfies: A(x) = exp( Integral B(x) dx ) such that B(x) = exp(1+x - exp(x)) * exp( Integral A(x) dx ), where the constant of integration is zero.
 * @author Gregory Morse
 */
public class A268170 extends Sequence0 {

  private final List<Z> mA = new ArrayList<>();
  private final List<Z> mB = new ArrayList<>();
  private final boolean mSecond;

  protected A268170(final boolean second) {
    mSecond = second;
  }

  /** Construct the sequence. */
  public A268170() {
    this(false);
  }

  @Override
  public Z next() {
    final int n = mA.size();
    if (n == 0) {
      mA.add(Z.ONE);
      mB.add(Z.ONE);
    } else {
      // A' = A*B and B' = B*(A+1-exp(x)).
      Z a = Z.ZERO;
      Z b = Z.ZERO;
      for (int k = 0; k < n; ++k) {
        final Z t = Binomial.binomial(n - 1, k).multiply(mB.get(n - 1 - k));
        a = a.add(t.multiply(mA.get(k)));
        if (k != 0) {
          b = b.add(t);
        }
      }
      mA.add(a);
      mB.add(a.subtract(b));
    }
    return (mSecond ? mB : mA).get(n);
  }
}
