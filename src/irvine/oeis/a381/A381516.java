package irvine.oeis.a381;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.array.LongDynamicLongArray;

/**
 * A381516 a(n) = 1 + number of divisors of n within the sequence up to a(n-1).
 * @author Gregory Morse
 */
public class A381516 extends Sequence0 {

  private final LongDynamicLongArray mFreq = new LongDynamicLongArray();
  private long mN = -1;

  @Override
  public Z next() {
    long count = 1;
    if (++mN > 0) {
      for (final Z d : Jaguar.factor(mN).divisors()) {
        count += mFreq.get(d.longValueExact());
      }
    }
    mFreq.add(count, 1);
    return Z.valueOf(count);
  }
}
