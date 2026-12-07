package irvine.oeis.a087;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A087677 Consider recurrence b(0) = n/3, b(n) = b(0)*floor(b(n-1)); sequence gives first integer reached, or -1 if no integer is ever reached.
 * @author Sean A. Irvine
 */
public class A087677 extends AbstractSequence {

  private long mN = 5;

  /** Construct the sequence. */
  public A087677() {
    super(6);
  }

  @Override
  public Z next() {
    final Q b0 = new Q(++mN, 3);
    Q b = b0;
    while (!b.isInteger()) {
      b = b0.multiply(b.floor());
    }
    return b.toZ();
  }
}
