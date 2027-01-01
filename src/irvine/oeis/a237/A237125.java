package irvine.oeis.a237;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A237125 Number of partitions of n such that no part is a prime divisor of n.
 * @author Gregory Morse
 */
public class A237125 extends LambdaSequence {

  /** Construct the sequence. */
  public A237125() {
    super(0, n -> {
      if (n == 0) {
        return Z.ONE;
      }
      final Z[] p = Jaguar.factor(n).toZArray();
      Z sum = Z.ZERO;
      for (int mask = 0; mask < 1 << p.length; ++mask) {
        long k = n;
        for (int j = 0; j < p.length; ++j) {
          if ((mask & (1 << j)) != 0) {
            k -= p[j].longValue();
          }
        }
        final Z term = Functions.PARTITIONS.z(k);
        sum = (Integer.bitCount(mask) & 1) == 0 ? sum.add(term) : sum.subtract(term);
      }
      return sum;
    });
  }
}
