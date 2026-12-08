package irvine.oeis.a250;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;

/**
 * A250244 Permutation of natural numbers: a(n) = A249741(A055396(n+1), a(A246277(n+1))).
 * @author Gregory Morse
 */
public class A250244 extends CachedSequence {

  /** Construct the sequence. */
  public A250244() {
    this(new EratosthenesFactorization());
  }

  private A250244(final EratosthenesFactorization model) {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ONE;
      }
      final Z m = n.add(1);
      return model.entry(model.row(m), self.a(model.column(m, true)), false).subtract(1);
    });
  }
}
