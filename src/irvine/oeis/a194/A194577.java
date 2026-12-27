package irvine.oeis.a194;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunction1Sequence;

/**
 * A194577 a(1)=1 and for n&gt;=2 Sum_{k=1..n} a(k)*(-1)^floor(n/k)=0.
 * @author Gregory Morse
 */
public class A194577 extends MemoryFunction1Sequence<Z> {

  private int mN = 0;

  /** Construct the sequence. */
  public A194577() {
    super(1);
  }

  @Override
  protected Z compute(final int n) {
    if (n <= 2) {
      return n == 0 ? Z.ZERO : Z.ONE;
    }
    // Subtract consecutive defining sums. Only divisors of n change sign.
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final int k = d.intValue();
      if (k < n) {
        sum = ((n / k) & 1) == 0 ? sum.add(get(k)) : sum.subtract(get(k));
      }
    }
    return sum.multiply2();
  }

  @Override
  public Z next() {
    return get(++mN);
  }
}
