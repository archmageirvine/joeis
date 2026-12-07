package irvine.oeis.a011;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A011789 Number of single-source directed animals of size n+1 on the lattice L_4, in which each vertex (i,j) has arcs to the four vertices (i+k,j+1), k = 0..3.
 * @author Sean A. Irvine
 */
public class A011789 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    return Rationals.SINGLETON.sum(0, mN, k -> Binomial.binomial(new Q(5 * k, 2), mN).add(Binomial.binomial(new Q(5 * k + 3, 2), mN)).multiply(Binomial.binomial(mN, k))).toZ().divide2();
  }
}

