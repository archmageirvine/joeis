package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A175923 Index of the first occurrence of prime(n)-1 consecutive zeros in the sequence of Bell numbers reduced modulo the n-th prime prime(n).
 * @author Gregory Morse
 */
public class A175923 extends LambdaSequence {

  /** Construct the sequence. */
  public A175923() {
    super(1, n -> {
      final Z p = Functions.PRIME.z(n);
      final Q value = new Q(p).pow(p.longValueExact()).subtract(1).divide(p.subtract(1)).add(1).subtract(new Q(p)
        .pow(p.longValueExact()).subtract(p).divide(p.subtract(1).square()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
