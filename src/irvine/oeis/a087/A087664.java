package irvine.oeis.a087;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A087664 Consider recurrence b(0) = n/4, b(k) = b(k-1)*floor(b(k-1)); sequence gives number of steps to reach an integer, or -1 if no integer is ever reached.
 * @author Sean A. Irvine
 */
public class A087664 extends AbstractSequence {

  private long mN = 7;

  /** Construct the sequence. */
  public A087664() {
    super(8);
  }

  @Override
  public Z next() {
    Q b = new Q(++mN, 4);
    long cnt = 0;
    while (!b.isInteger()) {
      b = b.multiply(b.floor());
      ++cnt;
    }
    return Z.valueOf(cnt);
  }
}
