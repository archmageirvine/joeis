package irvine.oeis.a349;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a348.A348779;

/**
 * A349406 a(n) = A349405(n)/A348779(n).
 * @author Gregory Morse
 */
public class A349406 extends LambdaSequence {

  /** Construct the sequence. */
  public A349406() {
    this(DirectSequence.forceCreate(1, new A348779()), DirectSequence.create(new A349405()));
  }

  private A349406(final DirectSequence a348779, final DirectSequence a349405) {
    super(1, n -> {
      final Q value = new Q(a349405.a(Z.valueOf(n)), a348779.a(Z.valueOf(n)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
