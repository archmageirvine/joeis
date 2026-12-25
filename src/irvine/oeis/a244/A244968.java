package irvine.oeis.a244;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a228.A228110;

/**
 * A244968 Area between two valleys at height 0 under the infinite Dyck path related to partitions in which the k-th ascending line segment has A141285(k) steps and the k-th descending line segment has A194446(k) steps, k &gt;= 1, multiplied by 2.
 * @author Gregory Morse
 */
public class A244968 extends Sequence1 {

  private final A228110 mPath = new A228110();

  /** Construct the sequence. */
  public A244968() {
    mPath.skip();
  }

  @Override
  public Z next() {
    Z total = Z.ZERO;
    Z h;
    while (!(h = mPath.next()).isZero()) {
      total = total.add(h);
    }
    return total;
  }
}
