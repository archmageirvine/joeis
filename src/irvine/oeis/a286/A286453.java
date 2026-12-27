package irvine.oeis.a286;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a061.A061395;

/**
 * A286453 Compound filter: a(n) = P(A061395(n), A286465(n)), where P(n,k) is sequence A000027 used as a pairing function.
 * @author Gregory Morse
 */
public class A286453 extends LambdaSequence {

  /** Construct the sequence. */
  public A286453() {
    this(DirectSequence.create(new A061395()), DirectSequence.forceCreate(1, new A286465()));
  }

  private A286453(final DirectSequence a061395, final DirectSequence a286465) {
    super(1, n -> {
      final Q value = new Q(1, 2).multiply(a061395.a(Z.valueOf(n)).add(a286465.a(Z.valueOf(n))).square().add(2)
        .subtract(a061395.a(Z.valueOf(n))).subtract(a286465.a(Z.valueOf(n)).multiply(3)));
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
