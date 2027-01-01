package irvine.oeis.a177;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A177835 Primes p for which a smaller prime q exists with A000120(q) &gt;= 2*A000120(p)-1.
 * @author Gregory Morse
 */
public class A177835 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private int mMax = 0;

  @Override
  public Z next() {
    while (true) {
      final Z p = mPrimes.next();
      if (2 * p.bitCount() - 1 <= mMax) {
        return p;
      }
      mMax = Math.max(mMax, p.bitCount());
    }
  }
}
