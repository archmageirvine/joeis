package irvine.oeis.a286;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a144.A144845;

/**
 * A286517 a(n) = b(2*n)/b(2*n+1) where b(n) = denominator(Bernoulli_{n}(x)).
 * @author Gregory Morse
 */
public class A286517 extends LambdaSequence {

  /** Construct the sequence. */
  public A286517() {
    this(DirectSequence.forceCreate(0, new A144845()));
  }

  private A286517(final DirectSequence a144845) {
    super(1, n -> {
      final Q value = new Q(a144845.a(Z.valueOf(2).multiply(n)), a144845.a(Z.valueOf(2).multiply(n).add(1)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
