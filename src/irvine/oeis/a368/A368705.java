package irvine.oeis.a368;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A368705 Number of squarefree numbers that are less than n, not dividing n, and relatively prime to n.
 * @author Gregory Morse
 */
public class A368705 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ZERO;
    }
    final List<Long> signedDivisors = new ArrayList<>();
    signedDivisors.add(1L);
    for (final Z p : Jaguar.factor(mN).toZArray()) {
      final int size = signedDivisors.size();
      for (int j = 0; j < size; ++j) {
        signedDivisors.add(-p.longValueExact() * signedDivisors.get(j));
      }
    }
    long count = 0;
    final long limit = mN - 1;
    for (long d = 1; d <= limit / d; ++d) {
      if (Functions.GCD.l(d, mN) == 1) {
        final int mu = Functions.MOBIUS.i(d);
        if (mu != 0) {
          final long upper = limit / (d * d);
          long coprime = 0;
          for (final long e : signedDivisors) {
            coprime += upper / e;
          }
          count += mu * coprime;
        }
      }
    }
    return Z.valueOf(count - 1);
  }
}
