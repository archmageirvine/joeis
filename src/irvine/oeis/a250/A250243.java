package irvine.oeis.a250;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;

/**
 * A250243 Permutation of natural numbers: a(n) = A246275(A055396(n+1), a(A078898(n+1))).
 * @author Gregory Morse
 */
public class A250243 extends CachedSequence {

  /** Construct the sequence. */
  public A250243() {
    this(new EratosthenesFactorization());
  }

  private A250243(final EratosthenesFactorization model) {
    super(1, (self, n) -> n.isOne() ? Z.ONE : model.entry(model.row(n.add(1)), self.a(model.column(n.add(1), false)), true).subtract(1));
  }
}
