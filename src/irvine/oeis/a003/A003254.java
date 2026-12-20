package irvine.oeis.a003;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a005.A005206;

/**
 * A003254 The number m such that A003233(m) = A005206(A003234(n)).
 * @author Sean A. Irvine
 */
public class A003254 extends A003234 {

  private final A005206 mS = new A005206();

  @Override
  public Z next() {
    final Z n = mS.a(super.next());
    final Sequence s = new A003233();
    long m = 1;
    while (!s.next().equals(n)) {
      ++m;
    }
    return Z.valueOf(m);
  }

}
