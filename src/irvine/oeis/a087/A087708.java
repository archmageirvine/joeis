package irvine.oeis.a087;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087708 First integer &gt; n reached under iteration of map x -&gt; (5/3)*ceiling(x) when started at n, or -1 if no such integer is ever reached.
 * @author Sean A. Irvine
 */
public class A087708 extends Sequence1 {

  private static final Q C = new Q(5, 3);
  private long mN = 0;

  @Override
  public Z next() {
    Q t = new Q(++mN);
    do {
      t = C.multiply(t.ceiling());
    } while (!t.isInteger());
    return t.toZ();
  }
}
