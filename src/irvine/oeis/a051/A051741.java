package irvine.oeis.a051;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a014.A014011;

/**
 * A051741 Associated with a chi-inequality greedy algorithm.
 * @author Sean A. Irvine
 */
public class A051741 extends Sequence1 {

  private final A014011 mSource = new A014011();

  private Z mA = mSource.next();
  private long mN = 1;

  @Override
  public Z next() {
    ++mN;
    final Z t = mA;
    mA = mSource.next();
    return mA.multiply(mN + 1).subtract(t.multiply(mN));
  }
}
