package irvine.oeis.a129;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A129294 Number of divisors of n^3 - 1 that are not greater than n.
 * @author Gregory Morse
 */
public class A129294 extends LambdaSequence {

  /** Construct the sequence. */
  public A129294() {
    super(1, n -> {
      if (n == 1) {
        return Z.ONE;
      }
      final Z m = Z.valueOf(n);
      long count = 0;
      for (final Z d : Jaguar.factor(m.pow(3).subtract(1)).divisors()) {
        if (d.compareTo(m) <= 0) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
