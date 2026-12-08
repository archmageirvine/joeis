package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;

/**
 * A269865 Permutation of natural numbers: a(1) = 1, a(2n) = 2*a(n), a(2n+1) = A250469(1+a(n)).
 * @author Gregory Morse
 */
public class A269865 extends CachedSequence {

  /** Construct the sequence. */
  public A269865() {
    this(new EratosthenesFactorization());
  }

  private A269865(final EratosthenesFactorization model) {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ONE;
      }
      final Z parent = self.a(n.divide2());
      return n.isEven() ? parent.multiply2() : model.shift(parent.add(1), 1);
    });
  }
}
