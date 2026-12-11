package irvine.oeis.a272;

import irvine.math.z.Z;
import irvine.oeis.base.StreamingHighlyCompositeNumbers;

/**
 * A272605 a(1) = 1, for n&gt;=1 a(n) is the largest prime factor of A002182(n).
 * @author Gregory Morse
 */
public class A272605 extends StreamingHighlyCompositeNumbers {

  @Override
  public Z next() {
    super.next();
    return largestPrime();
  }
}
