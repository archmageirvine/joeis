package irvine.oeis.a317;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt2Sequence;

/**
 * A317329 Number of permutations of [n] with equal lengths of increasing runs.
 * @author Gregory Morse
 */
public class A317329 extends MemoryFunctionInt2Sequence<Z> {

  private int mN = 0;

  /** Construct the sequence. */
  public A317329() {
    super(1);
  }

  @Override
  protected Z compute(final int n, final int m) {
    Z sum = n == 0 ? Z.ONE : Z.ZERO;
    for (int k = m; k <= n; k += m) {
      final Z term = Binomial.binomial(n, k).multiply(get(n - k, m));
      sum = ((k / m) & 1) == 1 ? sum.add(term) : sum.subtract(term);
    }
    return sum;
  }

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(++mN).divisors()) {
      sum = sum.add(get(mN, d.intValue()));
    }
    return sum;
  }
}
