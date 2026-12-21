package irvine.oeis.a113;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a100.A100619;

/**
 * A113535 Ascending descending base exponent transform of the tribonacci substitution (A100619).
 * @author Gregory Morse
 */
public class A113535 extends LambdaSequence {

  /** Construct the sequence. */
  public A113535() {
    this(DirectSequence.forceCreate(1, new A100619()));
  }

  private A113535(final DirectSequence a100619) {
    super(1, n -> {
      final Q value = Rationals.SINGLETON.sum(1, n, k -> new Q(a100619.a(Z.valueOf(k))).pow(a100619.a(Z.valueOf(n)
        .subtract(k).add(1)).longValueExact()));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
