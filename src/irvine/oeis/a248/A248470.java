package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A248470 Put a [+] b = A(A(a) + A(b)), where A = A007913; a(n) is the [+]-sum of binomial(n,i), i=0,...,n.
 * @author Gregory Morse
 */
public class A248470 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ONE;
    for (int k = 1; k <= mN; ++k) {
      sum = Functions.CORE.z(sum.add(Functions.CORE.z(Functions.BINOMIAL.z(mN, k))));
    }
    return sum;
  }
}
