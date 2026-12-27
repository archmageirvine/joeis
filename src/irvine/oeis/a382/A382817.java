package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a007.A007318;

/**
 * A382817 a(n) = number of primes among the partial sums of row n of Pascal's triangle (A007318).
 * @author Gregory Morse
 */
public class A382817 extends Sequence0 {

  private final A007318 mPascal = new A007318();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    long count = 0;
    for (int k = 0; k <= mN; ++k) {
      sum = sum.add(mPascal.next());
      if (sum.isProbablePrime()) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
