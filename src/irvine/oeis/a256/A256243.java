package irvine.oeis.a256;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A256243 Smallest positive integer m such that n + 2m is a square.
 * @author Gregory Morse
 */
public class A256243 extends LambdaSequence {

  /** Construct the sequence. */
  public A256243() {
    super(1, n -> {
      final Z s = Functions.SQRT.z(n);
      final Q value = new Q((!s.subtract(n).mod(Z.valueOf(2)).isZero() ? s.add(1) : s.add(2)).pow(2).subtract(n), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
