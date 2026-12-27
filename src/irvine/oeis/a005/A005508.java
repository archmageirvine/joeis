package irvine.oeis.a005;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A005508 Number of unrooted triangulations with reflection symmetry of a disk with one internal node and n+3 nodes on the boundary.
 * @author Gregory Morse
 */
public class A005508 extends Sequence0 {

  private long mN = -1;

  protected Z count(final long k, final Z binomial, final boolean even) {
    return even
      ? binomial.multiply(7 * k + 2).divide(k + 1).divide(k + 2)
      : binomial.multiply(2 * k + 1).multiply(12).divide(k + 2).divide(k + 3);
  }

  @Override
  public Z next() {
    final long k = ++mN / 2;
    return count(k, Binomial.binomial(2 * k, k), (mN & 1) == 0);
  }
}
