package irvine.oeis.a250;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;

/**
 * A250248 Permutation of natural numbers: a(1) = 1, a(n) = A246278(a(A055396(n)),A078898(n)).
 * @author Gregory Morse
 */
public class A250248 extends CachedSequence {

  /** Construct the sequence. */
  public A250248() {
    this(new EratosthenesFactorization());
  }

  private A250248(final EratosthenesFactorization model) {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ONE;
      }
      return model.entry(self.a(model.row(n)).intValueExact(), model.column(n, false), true);
    });
  }
}
