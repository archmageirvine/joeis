package irvine.oeis.a057;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A057176 a(0) = 1; for n &gt;= 1, a(n) = Sum_{j=0..a(n-1) mod n} a(j).
 * @author Sean A. Irvine
 */
public class A057176 extends CachedSequence {

  /** Construct the sequence. */
  public A057176() {
    super(0);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 0) {
      return Z.ONE;
    }
    return Integers.SINGLETON.sum(0, (int) a(n - 1).mod(n), k -> a(k));
  }
}
