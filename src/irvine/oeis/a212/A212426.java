package irvine.oeis.a212;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A212426 a(n) = A212425(n) / (2*n-1).
 * @author Gregory Morse
 */
public class A212426 extends LambdaSequence {

  /** Construct the sequence. */
  public A212426() {
    this(DirectSequence.forceCreate(1, new A212425()));
  }

  private A212426(final DirectSequence a212425) {
    super(1, n -> {
      final Q value = new Q(a212425.a(Z.valueOf(n)), Z.valueOf(2).multiply(n).subtract(1));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
