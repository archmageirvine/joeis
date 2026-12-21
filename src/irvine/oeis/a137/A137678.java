package irvine.oeis.a137;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A137678 Consider the consecutive composite numbers between prime(n) and prime(n+1). Letting k = prime(n+1)-prime(n)-1, a(n) is the number of these numbers that have all prime factors less than k.
 * @author Gregory Morse
 */
public class A137678 extends A000040 {

  @Override
  public Z next() {
    final long p = super.next().longValueExact();
    final long q = mPrime.nextPrime(p);
    long count = 0;
    for (long k = p + 1; k < q; ++k) {
      if (Functions.GPF.l(k) < q - p - 1) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
