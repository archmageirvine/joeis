package irvine.oeis.a255;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a005.A005811;

/**
 * A255337 After a(0) = 0, the first differences of A255057: for n &gt;= 1: a(n) = A255057(n) - A255057(n-1).
 * @author Gregory Morse
 */
public class A255337 extends LambdaSequence {

  /** Construct the sequence. */
  public A255337() {
    this(DirectSequence.create(new A005811()), DirectSequence.forceCreate(0, new A255056()));
  }

  private A255337(final DirectSequence a005811, final DirectSequence a255056) {
    super(0, n -> {
      final Q value = new Q(a005811.a(a255056.a(Z.valueOf(n))), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
