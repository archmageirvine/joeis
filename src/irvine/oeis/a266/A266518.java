package irvine.oeis.a266;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a262.A262071;

/**
 * A266518 Number of ordered partitions of a 2n-set with nondecreasing block sizes and maximal block size equal to n.
 * @author Gregory Morse
 */
public class A266518 extends Sequence0 {

  private final A262071 mTriangle = new A262071();
  private int mN = -1;

  @Override
  public Z next() {
    // Choose the final n-set and allow any partition of the remaining n labels.
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      sum = sum.add(mTriangle.next());
    }
    return Binomial.binomial(2L * mN, mN).multiply(sum);
  }
}
