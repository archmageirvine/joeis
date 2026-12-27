package irvine.oeis.a090;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000161;

/**
 * A090735 Number of positive squarefree numbers &lt;= n that can be expressed as a sum of 2 squares &gt; 0.
 * @author Gregory Morse
 */
public class A090735 extends Sequence1 {

  private final Sequence mCounts = new A000161().skip(1);
  private long mN = 0;
  private long mCount = 0;

  @Override
  public Z next() {
    final Z count = mCounts.next();
    if (++mN > 1 && count.signum() > 0 && Functions.MOBIUS.i(mN) != 0) {
      ++mCount;
    }
    return Z.valueOf(mCount);
  }
}
