package irvine.oeis.a193;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt2Sequence;

/**
 * A193363 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} (n+1)^n * x^n * A((n+1)*x)^n/n! * exp(-(n+1)*x*A((n+1)*x)).
 * @author Gregory Morse
 */
public class A193363 extends MemoryFunctionInt2Sequence<Z> {

  private final IntFunction<Z> mWeight;
  private final IntFunction<Z> mScale;
  private final int mStep;
  private final List<Z> mA = new ArrayList<>();

  /**
   * Construct a sequence with summands u(k)^k exp(-u(k))/k!,
   * where u(k) = weight(k) x A(scale(k) x^step).
   * @param weight multiplier
   * @param scale argument multiplier
   * @param step argument exponent
   */
  protected A193363(final IntFunction<Z> weight, final IntFunction<Z> scale, final int step) {
    super(0);
    mWeight = weight;
    mScale = scale;
    mStep = step;
  }

  /** Construct the sequence. */
  public A193363() {
    this(k -> Z.valueOf(k + 1), k -> Z.valueOf(k + 1), 1);
  }

  @Override
  protected Z compute(final int n, final int j) {
    // Coefficient of x^n in A(x)^j.
    if (j == 1) {
      return mA.get(n);
    }
    Z sum = Z.ZERO;
    for (int i = 0; i <= n; ++i) {
      sum = sum.add(mA.get(i).multiply(get(n - i, j - 1)));
    }
    return sum;
  }

  @Override
  public Z next() {
    final int n = mA.size();
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    for (int j = n; j > 0; j -= mStep) {
      final int r = (n - j) / mStep;
      // Collect all powers u(k)^j from the exponential as a finite difference.
      Z diff = Z.ZERO;
      for (int k = 0; k <= j; ++k) {
        diff = diff.signedAdd(((j - k) & 1) == 0, Binomial.binomial(j, k).multiply(mWeight.apply(k).pow(j)).multiply(mScale.apply(k).pow(r)));
      }
      sum = sum.add(get(r, j).multiply(diff.divide(Functions.FACTORIAL.z(j))));
    }
    mA.add(sum);
    return sum;
  }
}
