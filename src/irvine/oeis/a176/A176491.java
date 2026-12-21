package irvine.oeis.a176;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * A176491 Triangle T(n,k) = binomial(n,k) + A176490(n,k) - 1 read along rows 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A176491 extends A176490 {

  @Override
  protected Z compute(final int n, final int k) {
    return super.compute(n, k).add(Binomial.binomial(n, k)).subtract(1);
  }
}
