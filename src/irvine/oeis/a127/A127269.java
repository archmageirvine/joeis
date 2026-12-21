package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A127269 Suppose the sum of the prime factors of the composites between prime(n) and prime(n+1) is prime. Sequence gives prime(n).
 * @author Gregory Morse
 */
public class A127269 extends A000040 {

  @Override
  public Z next() {
    while (true) {
      final Z p = super.next();
      final Z q = mPrime.nextPrime(p);
      Z sum = Z.ZERO;
      for (Z k = p.add(1); k.compareTo(q) < 0; k = k.add(1)) {
        sum = sum.add(Functions.SOPFR.z(k));
      }
      if (sum.isProbablePrime()) {
        return p;
      }
    }
  }
}
