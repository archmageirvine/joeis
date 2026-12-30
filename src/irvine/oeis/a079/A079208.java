package irvine.oeis.a079;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;

/**
 * A079208 Number of isomorphism classes of associative non-commutative non-anti-associative anti-commutative closed binary operations on a set of order n, listed by class size.
 * @author Gregory Morse
 */
public class A079208 extends A079210 {

  private final Map<Z, Z> mCounts = new HashMap<>();
  private int mN = -1;

  @Override
  public Z next() {
    final Z size = super.next();
    if (Z.ONE.equals(size) && ++mN > 1) {
      mCounts.clear();
      for (final Z d : Jaguar.factor(mN).divisors()) {
        mCounts.merge(A079242.orbitSize(mN, d.intValueExact()), Z.ONE, Z::add);
      }
    }
    return mCounts.getOrDefault(size, Z.ZERO);
  }
}
