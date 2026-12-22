package irvine.oeis.a254;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A254118 Permutation of natural numbers: a(n) = A249745(1+A254103(n)) - 1.
 * @author Gregory Morse
 */
public class A254118 extends LambdaSequence {

  /** Construct the sequence. */
  public A254118() {
    this(DirectSequence.forceCreate(1, new A254116()));
  }

  private A254118(final DirectSequence a254116) {
    super(1, n -> {
      final Q value = new Q(a254116.a(Z.valueOf(n).add(n).add(1)).subtract(1), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
