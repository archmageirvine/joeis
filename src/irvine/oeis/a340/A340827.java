package irvine.oeis.a340;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A340827 Number of strict integer partitions of n into divisors of n whose length also divides n.
 * @author Gregory Morse
 */
public class A340827 extends Sequence1 {
  private int mN = 0;

  @Override
  public Z next() {
    final Z[] divisors = Jaguar.factor(++mN).divisorsSorted();
    final int count = divisors.length - 1;
    long sum = 0;
    for (int k = 0; k < count; ++k) {
      sum += divisors[k].intValueExact();
    }
    if (sum < mN) {
      return Z.ONE;
    }
    final boolean complement = sum < 2L * mN;
    final int target = complement ? (int) (sum - mN) : mN;
    // Store the counts for all lengths in separate digits; none can reach 2^(count+1).
    final int width = count + 1;
    final Z mask = Z.ONE.shiftLeft(width).subtract(1);
    final Z[] coefficients = new Z[target + 1];
    Arrays.fill(coefficients, Z.ZERO);
    coefficients[0] = Z.ONE;
    int reach = 0;
    for (int k = 0; k < count; ++k) {
      final int d = divisors[k].intValueExact();
      if (d > target) {
        break;
      }
      for (int j = reach; j >= 0; --j) {
        if (j <= target - d && !coefficients[j].isZero()) {
          coefficients[j + d] = coefficients[j + d].add(coefficients[j].shiftLeft(width));
        }
      }
      reach = (int) Math.min(target, (long) reach + d);
    }
    Z result = Z.ONE; // The singleton {n}.
    for (final Z divisor : divisors) {
      final int len = divisor.intValueExact();
      if (len > count) {
        break;
      }
      result = result.add(coefficients[target].shiftRight((long) width * (complement ? count - len : len)).and(mask));
    }
    return result;
  }
}
