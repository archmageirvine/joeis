package irvine.oeis.a188;

import irvine.math.MemoryFunction;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A188545 Fusible numbers.
 * @author Georg Fischer
 */
public class A188545 extends Sequence0 {

  private long mN = -1;

  // Erickson, Nivasch and Xu, arXiv:2003.14342, Algorithm 1 (strict successor).
  private final MemoryFunction<Q, Q> mSucc = new MemoryFunction<>() {
    @Override
    protected Q compute(final Q r) {
      if (r.signum() < 0) {
        return Q.ZERO;
      }
      final Q limit = r.subtract(Q.HALF);
      final Q target = limit.multiply(2);
      Q best = r.add(1);
      Q y = r;
      do {
        final Q x = getValue(target.subtract(y));
        y = getValue(target.subtract(x));
        best = best.min(x.add(y).add(1).divide(2));
        y = y.subtract(new Q(1, y.den()));
      } while (y.compareTo(limit) > 0);
      return best;
    }
  };

  @Override
  public Z next() {
    final Q gap = mSucc.getValue(new Q(++mN)).subtract(mN);
    return Z.valueOf(gap.den().bitLength() - 1);
  }
}
