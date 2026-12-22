package irvine.oeis.a269;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A269394 Permutation of natural numbers: a(n) = A269172(3*n) / 3.
 * @author Gregory Morse
 */
public class A269394 extends LambdaSequence {

  /** Construct the sequence. */
  public A269394() {
    this(DirectSequence.create(new A269172()));
  }

  private A269394(final DirectSequence a269172) {
    super(1, n -> {
      final Q value = new Q(a269172.a(Z.valueOf(3).multiply(n)), 3);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
