package irvine.oeis.a250;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;

/**
 * A250249 Permutation of natural numbers: a(1) = 1, a(n) = A083221(a(A055396(n)), a(A246277(n))).
 * @author Gregory Morse
 */
public class A250249 extends CachedSequence {

  /** Construct the sequence. */
  public A250249() {
    this(new EratosthenesFactorization());
  }

  private A250249(final EratosthenesFactorization model) {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ONE;
      }
      return model.entry(self.a(model.row(n)).intValueExact(), self.a(model.column(n, true)), false);
    });
  }
}
