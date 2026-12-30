package irvine.oeis.a256;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a241.A241956;

/**
 * A256070 Number of inequivalent n X n matrices with entry set {1,...,n}, where equivalence means permutations of rows or columns.
 * @author Gregory Morse
 */
public class A256070 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      sum = Binomial.binomial(mN, k).multiply(A241956.count(mN, mN, k)).subtract(sum);
    }
    return sum;
  }
}
