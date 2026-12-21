package irvine.oeis.a181;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt2Sequence;

/**
 * A181445 G.f. satisfies: A(x) = Sum_{n&gt;=0} log(1 + x*A(2^n*x))^n/n!.
 * @author Gregory Morse
 */
public class A181445 extends MemoryFunctionInt2Sequence<Z> {

  private final List<Z> mA = new ArrayList<>();

  /** Construct the sequence. */
  public A181445() {
    super(0);
  }

  @Override
  protected Z compute(final int n, final int k) {
    // [x^n] A(x)^k.
    if (k == 1) {
      return mA.get(n);
    }
    Z sum = Z.ZERO;
    for (int i = 0; i <= n; ++i) {
      sum = sum.add(mA.get(i).multiply(get(n - i, k - 1)));
    }
    return sum;
  }

  @Override
  public Z next() {
    final int n = mA.size();
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      sum = sum.add(get(n - k, k).multiply(Binomial.binomial(Z.ONE.shiftLeft(n - k), k)));
    }
    mA.add(sum);
    return sum;
  }
}
