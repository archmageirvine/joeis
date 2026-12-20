package irvine.oeis.a003;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.Sequence;
import irvine.oeis.a005.A005206;

/**
 * A003258 The number m such that c'(m) = A005206(A003231(n)), where c'(m) = A249115(m) is the m-th positive integer not in A003231.
 * @author Sean A. Irvine
 */
public class A003258 extends A003231 {

  private final A005206 mS = new A005206();

  @Override
  public Z next() {
    final Z n = mS.a(super.next());
    final Sequence s = new ComplementSequence(Z.ONE, new A003231());
    long m = 1;
    while (!s.next().equals(n)) {
      ++m;
    }
    return Z.valueOf(m);
  }

}
