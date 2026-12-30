package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A249695 a(n)=0, if A249441(n)=0; otherwise, a(n) is the smallest i such that A249441(n)^2 divides binomial(n,i).
 * @author Gregory Morse
 */
public class A249695 extends Sequence0 {

  private final A249441 mPrime = new A249441();
  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    final long p = mPrime.next().longValueExact();
    return p == 0 ? Z.ZERO : Z.valueOf(A249441.column(mN, p));
  }
}
