package irvine.oeis.a006;

import java.io.Serializable;

import irvine.math.MemoryFunction2;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A006282 Sorting numbers: number of comparisons in Batcher's parallel sort.
 * @author Sean A. Irvine
 */
public class A006282 extends CachedSequence {

  private static final class CFunction extends MemoryFunction2<Integer, Z> implements Serializable {

    @Override
    protected Z compute(final Integer m, final Integer n) {
      if ((long) m * n <= 1) {
        return Z.valueOf(m * (long) n);
      }
      return get((m + 1) / 2, (n + 1) / 2).add(get(m / 2, n / 2)).add((m + n - 1) / 2);
    }
  }

  private final CFunction mC = new CFunction();

  /** Construct the sequence. */
  public A006282() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ZERO;
    }
    return a((n + 1) / 2).add(a(n / 2)).add(mC.get((n + 1) / 2, n / 2));
  }

}
