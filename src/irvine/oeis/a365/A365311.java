package irvine.oeis.a365;

import irvine.math.z.Z;
import irvine.oeis.NonnegativeCombinations;
import irvine.oeis.Sequence0;

/**
 * A365311 Number of strict integer partitions with sum &lt;= n that can be linearly combined using nonnegative coefficients to obtain n.
 * @author Gregory Morse
 */
public class A365311 extends Sequence0 {

  private final boolean mGenerate;
  private int mN = -1;

  protected A365311(final boolean generate) {
    mGenerate = generate;
  }

  private Z count(final int n, final int min, final Z sums) {
    Z total = Z.ZERO;
    for (int j = min; j <= n; ++j) {
      final Z mask = NonnegativeCombinations.include(sums, j, mN);
      if (mask.testBit(mN) == mGenerate) {
        total = total.add(1);
      }
      total = total.add(count(n - j, j + 1, mask));
    }
    return total;
  }

  @Override
  public Z next() {
    return count(++mN, 1, Z.ONE);
  }

  /** Construct the sequence. */
  public A365311() {
    this(true);
  }
}
