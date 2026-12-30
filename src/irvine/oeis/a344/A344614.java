package irvine.oeis.a344;

import irvine.math.z.Z;
import irvine.oeis.memory.MemoryFunctionInt3Sequence;

/**
 * A344614 Number of compositions of n with no adjacent triples (..., x, y, z, ...) where x &lt; y &lt; z or x &gt; y &gt; z.
 * @author Gregory Morse
 */
public class A344614 extends MemoryFunctionInt3Sequence<Z> {

  private int mN = -1;

  /** Construct the sequence. */
  public A344614() {
    super(0);
  }

  @Override
  protected Z compute(final int n, final int last, final int direction) {
    if (n == 0) {
      return Z.ONE;
    }
    Z count = Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      final int step = last == 0 ? 0 : Integer.compare(k, last);
      if (step == 0 || step != direction) {
        count = count.add(get(n - k, k, step));
      }
    }
    return count;
  }

  @Override
  public Z next() {
    return get(++mN, 0, 0);
  }
}
