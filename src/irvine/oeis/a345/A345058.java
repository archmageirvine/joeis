package irvine.oeis.a345;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a011.A011772;

/**
 * A345058 Number of distinct k &gt; 0 for which A011772(k) = n.
 * @author Gregory Morse
 */
public class A345058 extends Sequence1 {

  private static final A011772 INDEX = new A011772();
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    final Z m = INDEX.a(mN);
    // Any other integer with the same least index divides T(m).
    long count = 0;
    for (final Z d : Jaguar.factor(m.multiply(m.add(1)).divide2()).divisors()) {
      if (INDEX.a(d).equals(m)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
