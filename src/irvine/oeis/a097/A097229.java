package irvine.oeis.a097;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A097229 Triangle read by rows: number of Motzkin paths by length and by number of humps.
 * @author Gregory Morse
 */
public class A097229 extends Sequence0 {

  private int mN = -1;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > mN / 2) {
      ++mN;
      mK = 0;
      return Z.ONE;
    }
    // Insert horizontal steps into Dyck paths counted by the Narayana numbers.
    return Integers.SINGLETON.sum(mK, mN / 2, i -> Binomial.binomial(mN, 2 * i)
      .multiply(Binomial.binomial(i, mK)).multiply(Binomial.binomial(i, mK - 1)).divide(i));
  }
}
