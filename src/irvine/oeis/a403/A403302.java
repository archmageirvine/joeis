package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.DirectSequence;
import irvine.oeis.a008.A008441;

/**
 * A403302 Expansion of Sum_{n&gt;=0} q^(2*(2*n+2)) * Product_{j&gt;=1} ((1 - q^(2*n+2*j+2))*(1 - q^(2*n+2*j+4)) / (1 - q^(2*n+2*j+1))^2).
 * @author Sean A. Irvine
 */
public class A403302 extends AbstractSequence {

  private final DirectSequence mA = DirectSequence.create(new A008441());
  private long mN = 3;

  /** Construct the sequence. */
  public A403302() {
    super(4);
  }

  @Override
  public Z next() {
    Z sum = Z.valueOf(++mN + 3).subtract(Functions.SIGMA0.z(2 * mN + 5));
    for (long j = mN & 1; j <= mN; j += 2) {
      sum = sum.subtract(mA.a(j));
    }
    return sum;
  }
}
