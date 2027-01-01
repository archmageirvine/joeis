package irvine.oeis.a360;

import java.util.HashSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A360119 Number of divisors of n which are not also differences between consecutive divisors, minus the number of differences between consecutive divisors of n which are not also divisors of n. Here the differences are counted with repetition if they occur more than once.
 * @author Gregory Morse
 */
public class A360119 extends LambdaSequence {

  /** Construct the sequence. */
  public A360119() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      final HashSet<Z> seen = new HashSet<>();
      long count = 1;
      for (int k = 1; k < d.length; ++k) {
        final Z diff = d[k].subtract(d[k - 1]);
        if (n % diff.longValueExact() == 0 && !seen.add(diff)) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
