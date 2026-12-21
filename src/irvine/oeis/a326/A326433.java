package irvine.oeis.a326;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A326433 E.g.f.: exp(-2) * Sum_{n&gt;=0} (exp(n*x) + 1)^n / n!.
 * @author Gregory Morse
 */
public class A326433 extends Sequence0 {

  private final int mA;
  private final int mB;
  private final List<Z> mX = new ArrayList<>();
  private final List<Z> mY = new ArrayList<>();
  private int mN = -1;

  /**
   * Construct the sequence of moments of X(X+Y) for independent Poisson variables.
   * @param a mean of X
   * @param b mean of Y
   */
  protected A326433(final int a, final int b) {
    mA = a;
    mB = b;
    mX.add(Z.ONE);
    mY.add(Z.ONE);
  }

  /** Construct the sequence. */
  public A326433() {
    this(1, 1);
  }

  private Z moment(final List<Z> moments, final int mean, final int n) {
    if (mean == 1) {
      return Functions.BELL.z(n);
    }
    while (moments.size() <= n) {
      final int k = moments.size() - 1;
      Z sum = Z.ZERO;
      for (int j = 0; j <= k; ++j) {
        sum = sum.add(Binomial.binomial(k, j).multiply(moments.get(j)));
      }
      moments.add(sum.multiply(mean));
    }
    return moments.get(n);
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      sum = sum.add(Binomial.binomial(mN, k).multiply(moment(mX, mA, mN + k)).multiply(moment(mY, mB, mN - k)));
    }
    return sum;
  }
}
