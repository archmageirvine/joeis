package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;

/**
 * A269863 Permutation of natural numbers: a(1) = 1, a(A269360(n)) = 2*a(n), a(A250469(1+n)) = 1 + 2*a(n).
 * @author Gregory Morse
 */
public class A269863 extends CachedSequence {

  /** Construct the sequence. */
  public A269863() {
    this(new EratosthenesFactorization());
  }

  private A269863(final EratosthenesFactorization model) {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ONE;
      }
      return n.isEven() ? self.a(model.shift(n.subtract(1), -1)).multiply2()
        : self.a(model.shift(n, -1).subtract(1)).multiply2().add(1);
    });
  }
}
