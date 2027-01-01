package irvine.oeis.a259;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a258.A258881;

/**
 * A259567 Number of subsequent numbers, starting with n, for which A258881(x) = x + (sum of squares of digits of x) is prime.
 * @author Gregory Morse
 */
public class A259567 extends Sequence0 {

  private final A258881 mSeq = new A258881();
  private long mN = -1;

  @Override
  public Z next() {
    long k = ++mN;
    while (mSeq.a(k).isProbablePrime()) {
      ++k;
    }
    return Z.valueOf(k - mN);
  }
}
