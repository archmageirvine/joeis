package irvine.oeis.a217;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A217984 Number of divisors of n^3 + 1 of the form k^3 + 1.
 * @author Gregory Morse
 */
public class A217984 extends LambdaSequence {

  /** Construct the sequence. */
  public A217984() {
    super(0, n -> {
      final Z m = Z.valueOf(n).pow(3).add(1);
      long count = 0;
      for (final Z d : Jaguar.factor(m).divisors()) {
        if (Predicates.CUBE.is(d.subtract(1))) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
