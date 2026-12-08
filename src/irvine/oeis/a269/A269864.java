package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;

/**
 * A269864 Permutation of natural numbers: a(1) = 1, a(2n) = A269360(a(n)), a(2n+1) = A250469(1+a(n)).
 * @author Gregory Morse
 */
public class A269864 extends CachedSequence {

  /** Construct the sequence. */
  public A269864() {
    this(new EratosthenesFactorization());
  }

  private A269864(final EratosthenesFactorization model) {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ONE;
      }
      final Z parent = self.a(n.divide2());
      return n.isEven() ? model.shift(parent, 1).add(1) : model.shift(parent.add(1), 1);
    });
  }
}
