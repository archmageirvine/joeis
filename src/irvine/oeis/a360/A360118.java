package irvine.oeis.a360;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A360118 Number of differences (not all necessarily distinct) between consecutive divisors of n which are not also divisors of n.
 * @author Gregory Morse
 */
public class A360118 extends LambdaSequence {

  /** Construct the sequence. */
  public A360118() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      long count = 0;
      for (int k = 1; k < d.length; ++k) {
        if (n % d[k].subtract(d[k - 1]).longValueExact() != 0) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
