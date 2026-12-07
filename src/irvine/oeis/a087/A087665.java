package irvine.oeis.a087;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A087665 Consider recurrence b(0) = n/4, b(k) = b(k-1)*floor(b(k-1)); sequence gives first integer reached, or -1 if no integer is ever reached.
 * @author Sean A. Irvine
 */
public class A087665 extends AbstractSequence {

  private long mN = 7;

  /** Construct the sequence. */
  public A087665() {
    super(8);
  }

  @Override
  public Z next() {
    Q b = new Q(++mN, 4);
    while (!b.isInteger()) {
      b = b.multiply(b.floor());
    }
    return b.toZ();
  }
}
