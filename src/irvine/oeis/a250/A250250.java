package irvine.oeis.a250;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;

/**
 * A250250 Permutation of natural numbers: a(1) = 1, a(n) = A246278(a(A055396(n)),a(A078898(n))).
 * @author Gregory Morse
 */
public class A250250 extends CachedSequence {

  /** Construct the sequence. */
  public A250250() {
    this(new EratosthenesFactorization());
  }

  private A250250(final EratosthenesFactorization model) {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ONE;
      }
      return model.entry(self.a(model.row(n)).intValueExact(), self.a(model.column(n, false)), true);
    });
  }
}
