package irvine.oeis.a095;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A095163 a(n) = smallest divisor d of n that occurs earlier in the sequence fewer than d times.
 * @author Gregory Morse
 */
public class A095163 extends Sequence1 {

  private final Map<Z, Long> mRemaining = new HashMap<>();
  private long mN;

  /**
   * Return the permitted number of uses of a divisor.
   * @param n current index
   * @param d selected divisor
   * @return initial allowance
   */
  protected long allowance(final long n, final Z d) {
    return n;
  }

  @Override
  public Z next() {
    for (final Z d : Jaguar.factor(++mN).divisorsSorted()) {
      final long left = mRemaining.getOrDefault(d, d.longValue());
      if (left > 0) {
        mRemaining.put(Z.valueOf(mN), allowance(mN, d));
        mRemaining.put(d, left - 1);
        return d;
      }
    }
    throw new IllegalStateException();
  }
}
