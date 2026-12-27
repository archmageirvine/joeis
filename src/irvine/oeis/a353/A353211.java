package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A353211 a(n) is the number of diagonalizable 2 X 2 matrices over GF(prime(n)).
 * @author Gregory Morse
 */
public class A353211 extends LambdaSequence {

  /** Construct the sequence. */
  public A353211() {
    super(1, n -> {
      final Z p = Functions.PRIME.z(n);
      final Q value = new Q(p.pow(4).subtract(p.square()).add(p.multiply(2)), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
