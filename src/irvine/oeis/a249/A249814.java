package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;

/**
 * A249814 "Mountains of Eratosthenes" permutation: a(1) = 1, a(n) = A249741(A001511(n), a(A003602(n))).
 * @author Gregory Morse
 */
public class A249814 extends CachedSequence {

  /** Construct the sequence. */
  public A249814() {
    this(new EratosthenesFactorization());
  }

  private A249814(final EratosthenesFactorization model) {
    super(1, (self, n) -> n.isOne() ? Z.ONE : model.entry(n.getLowestSetBit() + 1, self.a(n.makeOdd().add(1).divide2()), false).subtract(1));
  }
}
