package irvine.oeis.a221;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt2Sequence;

/**
 * A221100 E.g.f. satisfies: A(x) = 1 + x*Sum_{n&gt;=0} log(A(n*x))^n / n!.
 * @author Gregory Morse
 */
public class A221100 extends MemoryFunctionInt2Sequence<Z> {

  private final List<Z> mA = new ArrayList<>();
  private final boolean mShift;

  A221100(final boolean shift) {
    super(0);
    mShift = shift;
  }

  /** Construct the sequence. */
  public A221100() {
    this(true);
  }

  @Override
  protected Z compute(final int n, final int j) {
    // Partial Bell polynomials for B = A-1 or B = x*A.
    if (j == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int i = 1; i <= n - j + 1; ++i) {
      final Z b = mShift ? mA.get(i) : mA.get(i - 1).multiply(i);
      sum = sum.add(Binomial.binomial(n - 1, i - 1).multiply(b).multiply(get(n - i, j - 1)));
    }
    return sum;
  }

  @Override
  public Z next() {
    final int n = mA.size();
    final int r = mShift ? n - 1 : n;
    Z sum = r <= 0 ? Z.ONE : Z.ZERO;
    for (int j = 1; j <= r; ++j) {
      Z inner = Z.ZERO;
      for (int k = 1; k <= j; ++k) {
        inner = inner.add(Functions.STIRLING1.z(j, k).multiply(Z.valueOf(k).pow(mShift ? r : r - j)));
      }
      sum = sum.add(get(r, j).multiply(inner));
    }
    if (mShift && n > 0) {
      sum = sum.multiply(n);
    }
    mA.add(sum);
    return sum;
  }
}
