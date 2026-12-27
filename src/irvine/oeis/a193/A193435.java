package irvine.oeis.a193;

import java.util.ArrayList;
import java.util.function.IntFunction;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A193435 exp( Sum_{n&gt;=1} x^n / (n*(n+1)/2) )  =  Sum_{n&gt;=0} a(n)*x^n / (n!*(n+1)!).
 * @author Gregory Morse
 */
public class A193435 extends Sequence0 {

  private final IntFunction<Q> mExponent;
  private final IntFunction<Z> mScale;
  private final ArrayList<Q> mCoefficients = new ArrayList<>();
  private final ArrayList<Q> mDerivative = new ArrayList<>();

  protected A193435(final IntFunction<Q> exponent, final IntFunction<Z> scale) {
    mExponent = exponent;
    mScale = scale;
  }

  /** Construct the sequence. */
  public A193435() {
    this(n -> new Q(2, (long) n * (n + 1)), n -> Functions.FACTORIAL.z(n).square().multiply(n + 1));
  }

  @Override
  public Z next() {
    final int n = mCoefficients.size();
    if (n == 0) {
      mCoefficients.add(Q.ONE);
      return Z.ONE;
    }
    // Differentiate F = exp(B) before applying the output scale.
    mDerivative.add(mExponent.apply(n).multiply(n));
    Q sum = Q.ZERO;
    for (int k = 0; k < n; ++k) {
      sum = sum.add(mCoefficients.get(k).multiply(mDerivative.get(n - 1 - k)));
    }
    final Q term = sum.divide(n);
    mCoefficients.add(term);
    return term.multiply(mScale.apply(n)).toZ();
  }
}
