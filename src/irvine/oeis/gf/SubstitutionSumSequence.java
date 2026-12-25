package irvine.oeis.gf;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.MemoryFunction2;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Counts coefficients in sums formed from powers or compositions of a series.
 * @author Gregory Morse
 */
public class SubstitutionSumSequence extends AbstractSequence {

  private final boolean mCompose;
  private final List<Z> mCoefficients = new ArrayList<>();
  private boolean mZero;
  private final MemoryFunction2<Integer, Z> mPowers = new MemoryFunction2<>() {
    @Override
    protected Z compute(final Integer n, final Integer k) {
      if (k == 1) {
        return mCoefficients.get(n);
      }
      Z total = Z.ZERO;
      for (int j = 1; j <= n - k + 1; ++j) {
        total = total.add(mCoefficients.get(j).multiply(get(n - j, k - 1)));
      }
      return total;
    }
  };
  private final List<Z> mComposition = new ArrayList<>();

  /**
   * Construct the sequence.
   * @param compose use A(x)=x+Sum_{k&gt;=2} A(A(x^k)) rather than A(x)=x(1+Sum_{k&gt;=1} A(x^k)^k)
   */
  protected SubstitutionSumSequence(final boolean compose) {
    super(compose ? 0 : 1);
    mCompose = compose;
    mZero = compose;
    mCoefficients.add(Z.ZERO);
    mComposition.add(Z.ZERO);
  }

  private Z composition(final int d) {
    while (mComposition.size() <= d) {
      final int n = mComposition.size();
      Z total = Z.ZERO;
      for (int k = 1; k <= n; ++k) {
        total = total.add(mCoefficients.get(k).multiply(mPowers.get(n, k)));
      }
      mComposition.add(total);
    }
    return mComposition.get(d);
  }

  @Override
  public Z next() {
    if (mZero) {
      mZero = false;
      return Z.ZERO;
    }
    final int n = mCoefficients.size();
    Z value = Z.ZERO;
    if (n == 1) {
      value = Z.ONE;
    } else {
      final int m = mCompose ? n : n - 1;
      for (final Z d : Jaguar.factor(m).divisors()) {
        final int k = d.intValueExact();
        if (mCompose) {
          if (k < n) {
            value = value.add(composition(k));
          }
        } else if (k <= m / k) {
          value = value.add(mPowers.get(m / k, k));
        }
      }
    }
    mCoefficients.add(value);
    return value;
  }
}
