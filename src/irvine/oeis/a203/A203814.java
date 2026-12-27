package irvine.oeis.a203;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A203814 Number of numbers &lt;= n having as many distinct digits as n has.
 * @author Gregory Morse
 */
public class A203814 extends Sequence0 {

  private final long[] mCounts = new long[11];
  private long mN = -1;

  @Override
  public Z next() {
    return Z.valueOf(++mCounts[Functions.DISTINCT_DIGIT_COUNT.i(10, ++mN)]);
  }
}
