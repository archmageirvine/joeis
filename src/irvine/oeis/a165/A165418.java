package irvine.oeis.a165;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A165418 a(1) = 1. For n &gt;= 2, a(n) = sum a(k), where k is over the distinct values of the substrings in binary n, and where 1 &lt;= k &lt; n.
 * @author Sean A. Irvine
 */
public class A165418 extends CachedSequence {

  /** Construct the sequence. */
  public A165418() {
    super(1);
  }

  @Override
  protected Z compute(final Z n) {
    if (Z.ONE.equals(n)) {
      return Z.ONE;
    }
    final HashSet<Z> seen = new HashSet<>();
    Z sum = Z.ZERO;
    for (int i = 0; i < n.bitLength(); ++i) {
      Z k = Z.ZERO;
      for (int j = i; j >= 0; --j) {
        k = k.multiply2().add(n.testBit(j) ? 1 : 0);
        if (!k.isZero() && !k.equals(n) && seen.add(k)) {
          sum = sum.add(a(k));
        }
      }
    }
    return sum;
  }
}
