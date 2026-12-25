package irvine.oeis.a238;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a010.A010815;
import irvine.oeis.a015.A015716;

/**
 * A238450 Triangle read by rows: T(n,k) is the number of k's in all partitions of n into an odd number of distinct parts.
 * @author Gregory Morse
 */
public class A238450 extends Sequence1 {

  private final A015716 mAll = new A015716();
  private final DirectSequence mEuler = DirectSequence.create(new A010815());
  private int mN = 0;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 1;
    }
    // The odd-minus-even contribution of a marked part k is x^k*E(x)/(1-x^k).
    Z signed = Z.ZERO;
    for (int j = mN - mK; j >= 0; j -= mK) {
      signed = signed.add(mEuler.a(j));
    }
    return mAll.next().add(signed).divide2();
  }
}
