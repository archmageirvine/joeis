package irvine.oeis.a087;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A087704 Number of steps for iteration of map x -&gt; (5/3)*floor(x) to reach an integer &gt; n when started at n, or -1 if no such integer is ever reached.
11
 * @author Sean A. Irvine
 */
public class A087704 extends Sequence2 {

  private static final Q C = new Q(5, 3);
  private long mN = 1;

  @Override
  public Z next() {
    Q t = new Q(++mN);
    long cnt = 0;
    do {
      t = C.multiply(t.floor());
      ++cnt;
    } while (!t.isInteger());
    return Z.valueOf(cnt);
  }
}
