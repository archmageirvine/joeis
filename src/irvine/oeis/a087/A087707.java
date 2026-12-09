package irvine.oeis.a087;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087707 Number of steps for iteration of map x -&gt; (5/3)*ceiling(x) to reach an integer &gt; n when started at n, or -1 if no such integer is ever reached.
 * @author Sean A. Irvine
 */
public class A087707 extends Sequence1 {

  private static final Q C = new Q(5, 3);
  private long mN = 0;

  @Override
  public Z next() {
    Q t = new Q(++mN);
    long cnt = 0;
    do {
      t = C.multiply(t.ceiling());
      ++cnt;
    } while (!t.isInteger());
    return Z.valueOf(cnt);
  }
}
