package irvine.oeis.a403;

import irvine.math.MemoryFunction1;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403260 Irregular triangle read by rows: row n lists the positions of 0 in the palindromic word B(n) of length n, where B(1) = 0 and B(n) = B(floor(n/2)) 1^(n mod 2) B(floor(n/2)) for n &gt;= 2.
 * @author Sean A. Irvine
 */
public class A403260 extends Sequence1 {

  private int mN = 1;
  private int mM = -1;
  private final MemoryFunction1<String> mB = new MemoryFunction1<>() {
    @Override
    protected String compute(final int n) {
      if (n <= 1) {
        return "0";
      }
      return get(n / 2) + ((n & 1) == 0 ? "" : "1") + get(n / 2);
    }
  };

  @Override
  public Z next() {
    while (true) {
      mM = mB.get(mN).indexOf('0', mM + 1);
      if (mM >= 0) {
        return Z.valueOf(mM + 1);
      }
      ++mN;
    }
  }
}
