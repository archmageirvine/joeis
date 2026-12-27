package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a008.A008441;

/**
 * A403303 Expansion of Sum_{n&gt;=0} q^(3*(2*n+2)) * Product_{j&gt;=1} ((1 - q^(2*n+2*j+2))*(1 - q^(2*n+2*j+4)) / (1 - q^(2*n+2*j+1))^2).
 * @author Sean A. Irvine
 */
public class A403303 extends AbstractSequence {

  private final DirectSequence mA = DirectSequence.create(new A008441());
  private long mN = 5;
  private Z mB = Z.ZERO;

  /** Construct the sequence. */
  public A403303() {
    super(6);
  }

  @Override
  public Z next() {
    ++mN;
    mB = mB.add(Z.NEG_ONE.pow(mN).multiply(Functions.SIGMA0.z(2 * mN + 1)));
    Z sum = Z.valueOf(mN + 5)
      .add(1 - (mN & 1))
      .add(Functions.SIGMA0.z(2 * mN + 3).multiply2())
      .subtract(Functions.SIGMA0.z(2 * mN + 5).multiply2())
      .subtract(Functions.SIGMA0.z(2 * mN + 9))
      .subtract(Z.NEG_ONE.pow(mN).multiply(mB).multiply2());
    for (long j = mN & 1; j <= mN; j += 2) {
      sum = sum.subtract(mA.a(j));
    }
    return sum;
  }
}
