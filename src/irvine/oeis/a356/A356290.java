package irvine.oeis.a356;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a015.A015128;

/**
 * A356290 a(n) = Sum_{k=0..n} binomial(3*n, n-k) * v(k), where v(k) is the number of overpartitions of n (A015128).
 * @author Gregory Morse
 */
public class A356290 extends Sequence0 {

  private final DirectSequence mCounts = DirectSequence.create(0, new A015128());
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      sum = sum.add(mCounts.a(k).multiply(Binomial.binomial(3L * mN, mN - k)));
    }
    return sum;
  }
}
