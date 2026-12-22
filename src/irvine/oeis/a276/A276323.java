package irvine.oeis.a276;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.A005259;

/**
 * A276323 a(n) = (binomial(2 * prime(n + 3), prime(n + 3)) * A005259(prime(n + 3) - 1) - 2)/prime(n + 3)^5 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A276323 extends LambdaSequence {

  /** Construct the sequence. */
  public A276323() {
    this(DirectSequence.forceCreate(0, new A005259()));
  }

  private A276323(final DirectSequence a005259) {
    super(1, n -> {
      final Q value = new Q(Functions.BINOMIAL.z(Functions.PRIME.z(Z.valueOf(n).add(3)).multiply(2),
        Functions.PRIME.z(Z.valueOf(n).add(3))).multiply(a005259.a(Functions.PRIME.z(Z.valueOf(n).add(3))
        .subtract(1))).subtract(2), Functions.PRIME.z(Z.valueOf(n).add(3)).pow(5));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
