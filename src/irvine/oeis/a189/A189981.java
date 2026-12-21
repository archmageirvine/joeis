package irvine.oeis.a189;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Function2;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt2Sequence;

/**
 * A189981 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} log(1 + x*A(x)^n)^n/n!.
 * @author Gregory Morse
 */
public class A189981 extends MemoryFunctionInt2Sequence<Z> {

  private final List<Z> mA = new ArrayList<>();
  private final int mMultiplier;
  private final Function2 mStirling;

  /**
   * Construct the Stirling expansion of the implicit exponential series.
   * @param multiplier multiplier of the exponent of A
   * @param stirling signed first kind for log(1+x), second kind for exp(x)-1
   */
  protected A189981(final int multiplier, final Function2 stirling) {
    super(0);
    mMultiplier = multiplier;
    mStirling = stirling;
  }

  /** Construct the sequence. */
  public A189981() {
    this(1, Functions.STIRLING1);
  }

  @Override
  protected Z compute(final int n, final int m) {
    // E.g.f. coefficients of B = A^m, using A B' = m A' B.
    if (n == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int i = 1; i <= n; ++i) {
      sum = sum.add(Binomial.binomial(n, i).multiply((m + 1L) * i - n).multiply(mA.get(i)).multiply(get(n - i, m)));
    }
    return sum.divide(n);
  }

  @Override
  public Z next() {
    final int n = mA.size();
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    for (int j = 1; j <= n; ++j) {
      Z inner = Z.ZERO;
      for (int k = 1; k <= j; ++k) {
        inner = inner.add(mStirling.z(j, k).multiply(get(n - j, mMultiplier * j * k)));
      }
      sum = sum.add(Binomial.binomial(n, j).multiply(inner));
    }
    mA.add(sum);
    return sum;
  }
}
