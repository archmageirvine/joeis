package irvine.oeis.a227;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A227820 G.f.: 1/(1-x) = Sum_{n&gt;=0} a(n) * x^n * Sum_{k=0..n} binomial(n,k)^2 * (-x)^k*(1+x)^(n-k).
 * @author Gregory Morse
 */
public class A227820 extends Sequence0 {

  private final List<Z> mA = new ArrayList<>();
  private final boolean mReciprocal;

  protected A227820(final boolean reciprocal) {
    mReciprocal = reciprocal;
  }

  /** Construct the sequence. */
  public A227820() {
    this(false);
  }

  @Override
  public Z next() {
    final int n = mA.size();
    Z sum = Z.ONE;
    for (int j = 1; j < n; ++j) {
      final int k = n - j;
      Z coeff = Z.ZERO;
      for (int i = 0; i <= Math.min(j, k); ++i) {
        final long top = mReciprocal ? j + k - i - 1L : j - i;
        coeff = coeff.signedAdd((i & 1) == 0, Functions.BINOMIAL.z(j, i).square().multiply(Functions.BINOMIAL.z(top, k - i)));
      }
      sum = sum.subtract(mA.get(j).multiply(coeff));
    }
    mA.add(sum);
    return sum;
  }
}
