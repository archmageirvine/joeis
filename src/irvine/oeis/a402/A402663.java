package irvine.oeis.a402;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a002.A002426;

/**
 * A402663 a(n) = (n + 2) * Sum_{k=0..n} binomial(n, 2*k) * CatalanNumber(k).
 * @author Gregory Morse
 */
public class A402663 extends LambdaSequence {

  /** Construct the sequence. */
  public A402663() {
    this(DirectSequence.create(new A002426()));
  }

  private A402663(final DirectSequence a002426) {
    super(0, n -> {
      final Q value = new Q(a002426.a(Z.valueOf(n).add(1)).add(a002426.a(Z.valueOf(n)).multiply(3)), 2);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
