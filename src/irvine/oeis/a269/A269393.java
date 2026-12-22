package irvine.oeis.a269;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A269393 Permutation of natural numbers: a(n) = A269171(3*n) / 3.
 * @author Gregory Morse
 */
public class A269393 extends LambdaSequence {

  /** Construct the sequence. */
  public A269393() {
    this(DirectSequence.create(new A269171()));
  }

  private A269393(final DirectSequence a269171) {
    super(1, n -> {
      final Q value = new Q(a269171.a(Z.valueOf(3).multiply(n)), 3);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
