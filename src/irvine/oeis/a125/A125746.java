package irvine.oeis.a125;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A125746 a(n) = smallest divisor d of n such that n &lt;= {sum of d and all smaller divisors of n}.
 * @author Gregory Morse
 */
public class A125746 extends LambdaSequence {

  /** Construct the sequence. */
  public A125746() {
    super(1, n -> {
      long left = n;
      for (final Z d : Jaguar.factor(n).divisorsSorted()) {
        left -= d.longValueExact();
        if (left <= 0) {
          return d;
        }
      }
      throw new IllegalStateException();
    });
  }
}
