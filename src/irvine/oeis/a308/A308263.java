package irvine.oeis.a308;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunction1Sequence;

/**
 * A308263 Number of ordered factorizations of n into Lucas numbers (beginning at 2) &gt; 1.
 * @author Gregory Morse
 */
public class A308263 extends MemoryFunction1Sequence<Z> {

  private int mN = 0;

  /** Construct the sequence. */
  public A308263() {
    super(1);
  }

  @Override
  protected Z compute(final int n) {
    if (n == 1) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 0; ; ++k) {
      final long d = Functions.LUCAS.l(k);
      if (d > n) {
        return sum;
      }
      if (d > 1 && n % d == 0) {
        sum = sum.add(get((int) (n / d)));
      }
    }
  }

  @Override
  public Z next() {
    return get(++mN);
  }
}
