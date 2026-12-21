package irvine.oeis.a326;

import irvine.math.MemoryFunctionInt2;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A326427 E.g.f.: Sum_{n&gt;=0} ((1+x)^n + 1)^n * exp(-x*(1+x)^n) * x^n / n!.
 * @author Gregory Morse
 */
public class A326427 extends A326428 {

  // Replacing exp(x) by 1+x changes ordinary powers to falling factorials.
  private final MemoryFunctionInt2<Z> mFalling = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int t, final int l) {
      Z sum = Z.ZERO;
      for (int k = l; k <= t; ++k) {
        sum = sum.add(Functions.STIRLING1.z(t, k).multiply(A326427.super.weight(k, l)));
      }
      return sum;
    }
  };

  @Override
  protected Z weight(final int t, final int l) {
    return mFalling.get(t, l);
  }
}
