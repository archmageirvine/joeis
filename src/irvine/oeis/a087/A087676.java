package irvine.oeis.a087;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A087676 Consider recurrence b(0) = n/3, b(n) = b(0)*floor(b(n-1)); sequence gives number of steps to reach an integer, or -1 if no integer is ever reached.
 * @author Sean A. Irvine
 */
public class A087676 extends AbstractSequence {

  private long mN = 5;

  /** Construct the sequence. */
  public A087676() {
    super(6);
  }

  @Override
  public Z next() {
    final Q b0 = new Q(++mN, 3);
    Q b = b0;
    long cnt = 0;
    while (!b.isInteger()) {
      b = b0.multiply(b.floor());
      ++cnt;
    }
    return Z.valueOf(cnt);
  }
}
