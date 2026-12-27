package irvine.oeis.a403;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403344 Sum over necklaces with 2n red and 2n blue beads and exactly one fair diameter of the number of unordered pairs of distinct adjacent bead swaps that each create a second fair diameter when performed alone.
 * @author Sean A. Irvine
 */
public class A403344 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    return Binomial.binomial(2 * ++mN - 2, mN - 1).square().multiply(5 * mN - 4).divide(mN * mN);
  }
}
