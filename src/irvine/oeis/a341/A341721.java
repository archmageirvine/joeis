package irvine.oeis.a341;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A341721 a(n) = minimum number of total votes needed for one party to win if there are n voters divided into equal districts.
 * @author Gregory Morse
 */
public class A341721 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final long n = ++mN;
    long least = n;
    for (final Z divisor : Jaguar.factor(n).divisors()) {
      final long d = divisor.longValueExact();
      final long k = n / d;
      final long votes = (d / 2 + 1) * (k / 2 + 1) - (((d | k) & 1) == 0 ? 1 : 0);
      least = Math.min(least, votes);
    }
    return Z.valueOf(least);
  }
}
