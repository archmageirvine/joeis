package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;

/**
 * A249813 Permutation of natural numbers: a(1) = 1, a(n) = A000079(A055396(n+1)-1) * ((2 * a(A078898(n+1))) - 1).
 * @author Gregory Morse
 */
public class A249813 extends CachedSequence {

  /** Construct the sequence. */
  public A249813() {
    this(new EratosthenesFactorization());
  }

  private A249813(final EratosthenesFactorization model) {
    super(1, (self, n) -> n.isOne() ? Z.ONE : self.a(model.column(n.add(1), false)).multiply2().subtract(1).shiftLeft(model.row(n.add(1)) - 1));
  }
}
