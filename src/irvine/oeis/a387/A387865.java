package irvine.oeis.a387;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;
import irvine.oeis.memory.MemorySequence;

/**
 * A387865 Number of ways to write 2*n as p + p' + q, where p is a prime, p' is the first prime after p, and q is a practical number.
 * @author Gregory Morse
 */
public class A387865 extends Sequence1 {

  private final MemorySequence mPrimes = MemorySequence.cachedSequence(new A000040());
  private long mN = 0;

  @Override
  public Z next() {
    final Z n = Z.valueOf(++mN).multiply2();
    long count = 0;
    for (int k = 0; ; ++k) {
      final Z q = n.subtract(mPrimes.a(k)).subtract(mPrimes.a(k + 1));
      if (q.signum() <= 0) {
        return Z.valueOf(count);
      }
      if (Predicates.PRACTICAL.is(q)) {
        ++count;
      }
    }
  }
}
