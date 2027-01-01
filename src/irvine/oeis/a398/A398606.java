package irvine.oeis.a398;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a348.A348713;

/**
 * A398606 Primitive terms of A348713.
 * @author Gregory Morse
 */
public class A398606 extends Sequence1 {

  private final A348713 mSeq = new A348713();
  private final Set<Z> mPrimitive = new HashSet<>();

  private boolean primitive(final Z n) {
    // Unitary divisibility is transitive, so it suffices to check earlier primitive terms.
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (mPrimitive.contains(d) && d.gcd(n.divide(d)).isOne()) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    while (true) {
      final Z n = mSeq.next();
      if (primitive(n)) {
        mPrimitive.add(n);
        return n;
      }
    }
  }
}
