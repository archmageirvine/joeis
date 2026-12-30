package irvine.oeis.a345;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a011.A011772;

/**
 * A345056 a(n) is the next larger number k &gt; n for which A011772(k) = A011772(n), or n itself if no such larger number exists.
 * @author Gregory Morse
 */
public class A345056 extends Sequence1 {

  private static final A011772 INDEX = new A011772();
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    final Z m = INDEX.a(mN);
    // Any other integer with the same least index divides T(m).
    for (final Z d : Jaguar.factor(m.multiply(m.add(1)).divide2()).divisorsSorted()) {
      if (d.compareTo(mN) > 0 && INDEX.a(d).equals(m)) {
        return d;
      }
    }
    return mN;
  }
}
