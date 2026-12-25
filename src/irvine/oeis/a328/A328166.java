package irvine.oeis.a328;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A328166 Heinz number of the run-lengths of the divisors of n.
 * @author Gregory Morse
 */
public class A328166 extends LambdaSequence {

  /** Construct the sequence. */
  public A328166() {
    super(1, A328166::encode);
  }

  private static Z encode(final long n) {
    Z result = Z.ONE;
    Z previous = Z.ZERO;
    int length = 0;
    for (final Z d : Jaguar.factor(n).divisorsSorted()) {
      if (d.subtract(previous).compareTo(Z.ONE) != 0) {
        result = result.multiply(Functions.PRIME.z(length));
        length = 0;
      }
      previous = d;
      ++length;
    }
    return result.multiply(Functions.PRIME.z(length));
  }
}
