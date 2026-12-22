package irvine.oeis.a304;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;

/**
 * A304822 a(n) = A304821(n+3)/A304821(n) - 1.
 * @author Gregory Morse
 */
public class A304822 extends LambdaSequence {

  /** Construct the sequence. */
  public A304822() {
    this(DirectSequence.forceCreate(1, new A304821()));
  }

  private A304822(final DirectSequence a304821) {
    super(1, n -> {
      final Q value = new Q(a304821.a(Z.valueOf(n).add(3)), a304821.a(Z.valueOf(n))).subtract(1);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
