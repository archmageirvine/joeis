package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence3;

/**
 * A307219 a(n) is the number of partitions of (prime(n)^2 + 2)/3 into 3 squares.
 * @author Gregory Morse
 */
public class A307219 extends Sequence3 {

  private int mN = 2;

  @Override
  public Z next() {
    final long target = Functions.PRIME.z(++mN).square().add(2).divide(3).longValueExact();
    long count = 0;
    for (long a = 1; a * a <= target / 3; ++a) {
      final long rest = target - a * a;
      for (long b = a; b * b <= rest / 2; ++b) {
        if (Predicates.SQUARE.is(rest - b * b)) {
          ++count;
        }
      }
    }
    return Z.valueOf(count);
  }
}
