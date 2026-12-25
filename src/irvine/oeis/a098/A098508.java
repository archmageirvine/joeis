package irvine.oeis.a098;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000108;

/**
 * A098508 Second column of the inverse of a Catalan scaled binomial matrix (A098505).
 * @author Gregory Morse
 */
public class A098508 extends Sequence0 {

  private final A000108 mCatalan = new A000108();
  private long mN = -1;

  @Override
  public Z next() {
    return new Q(Binomial.binomial(++mN, 2), mCatalan.next()).num();
  }
}
