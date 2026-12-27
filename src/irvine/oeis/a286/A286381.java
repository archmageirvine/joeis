package irvine.oeis.a286;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a055.A055881;
import irvine.oeis.a278.A278236;

/**
 * A286381 Compound filter: a(n) = P(A055881(n), A278236(n)), where P(n,k) is sequence A000027 used as a pairing function.
 * @author Gregory Morse
 */
public class A286381 extends LambdaSequence {

  /** Construct the sequence. */
  public A286381() {
    this(DirectSequence.create(new A055881()), DirectSequence.create(new A278236()));
  }

  private A286381(final DirectSequence a055881, final DirectSequence a278236) {
    super(1, n -> {
      final Q value = new Q(1, 2).multiply(a055881.a(Z.valueOf(n)).add(a278236.a(Z.valueOf(n))).square().add(2)
        .subtract(a055881.a(Z.valueOf(n))).subtract(a278236.a(Z.valueOf(n)).multiply(3)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
