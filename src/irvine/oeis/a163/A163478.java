package irvine.oeis.a163;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A163478 Row sums of A163233 and A163235 divided by 3.
 * @author Gregory Morse
 */
public class A163478 extends LambdaSequence {

  /** Construct the sequence. */
  public A163478() {
    this(DirectSequence.forceCreate(0, new A163242()));
  }

  private A163478(final DirectSequence a163242) {
    super(0, n -> {
      final Q value = new Q(a163242.a(Z.valueOf(n)), 3);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
