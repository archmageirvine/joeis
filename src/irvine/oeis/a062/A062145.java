package irvine.oeis.a062;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A062145 Triangle read by rows: T(n, k) = [z^k] P(n, z) where P(n, z) = Sum_{k=0..n} binomial(n, k) * Pochhammer(n - k + c, k) * z^k / k! and c = 4.
 * @author Sean A. Irvine
 */
public class A062145 extends Sequence0 {

  private int mN = 0;
  private int mM = -1;
  private final int mAdd;

  protected A062145(final int index) {
    mAdd = index;
  }

  /** Construct the sequence. */
  public A062145() {
    this(3);
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return Binomial.binomial(mN, mM).multiply(Binomial.binomial(mN + mAdd, mM));
  }
}
