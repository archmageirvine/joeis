package irvine.oeis.a222;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A222059 a(n) = n-th harmonic-exponential number, multiplied by n!.
 * @author Gregory Morse
 */
public class A222059 extends LambdaSequence {

  /** Construct the sequence. */
  public A222059() {
    super(0, n -> {
      final Q value = Rationals.SINGLETON.sum(0, n, k -> new Q(Integers.SINGLETON.sum(0, k, i -> Z.valueOf(-1).pow(i)
        .multiply(Functions.BINOMIAL.z(Z.valueOf(k), Z.valueOf(i))).multiply(Z.valueOf(i).pow(n)))
        .multiply(Z.valueOf(-1).pow(k)), Functions.FACTORIAL.z(k)).multiply(Rationals.SINGLETON.sum(1, k,
        i -> new Q(1, i))).multiply(Functions.FACTORIAL.z(n)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
