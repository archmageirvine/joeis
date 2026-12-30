package irvine.oeis.a328;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328026 Number of divisible pairs of consecutive divisors of n.
 * @author Gregory Morse
 */
public class A328026 extends LambdaSequence {

  /** Construct the sequence. */
  public A328026() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      long count = 0;
      for (int k = 1; k < d.length; ++k) {
        if (d[k].mod(d[k - 1]).isZero()) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
