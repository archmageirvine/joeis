package irvine.oeis.a060;

import irvine.math.set.Tricoverings;
import irvine.math.z.Z;
import irvine.oeis.a188.A188445;

/**
 * A060486 Tricoverings of an n-set.
 * @author Sean A. Irvine
 */
public class A060486 extends A188445 {
  private final Tricoverings mCounts = new Tricoverings(false);
  private int mN = -1;

  /** Construct the sequence. */
  public A060486() {
    setOffset(0);
  }

  @Override
  public Z next() {
    return mCounts.row(++mN).coeff(0);
  }
}
