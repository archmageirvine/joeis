package irvine.oeis.a243;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a022.A022166;

/**
 * A243950 Sum of the squares of q-binomial coefficients for q=2 in row n of triangle A022166, for n &gt;= 0.
 * @author Gregory Morse
 */
public class A243950 extends Sequence0 {

  /** Construct the sequence. */
  public A243950() {
    super();
  }

  private final A022166 mBinomial = new A022166();
  private long mN = -1;

  @Override
  public Z next() {
    Z total = Z.ZERO;
    ++mN;
    for (long k = 0; k <= mN; ++k) {
      total = total.add(mBinomial.next().square());
    }
    return total;
  }
}
