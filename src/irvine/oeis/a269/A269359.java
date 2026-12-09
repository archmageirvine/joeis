package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;

/**
 * A269359 Self-inverse permutation of natural numbers: a(1)=1, a(A269360(n)) = A250469(1+a(n)), a(A250469(1+n)) = A269360(a(n)).
 * A269360(a(n)).
 * @author Gregory Morse
 */
public class A269359 extends CachedSequence {

  /** Construct the sequence. */
  public A269359() {
    this(new EratosthenesFactorization());
  }

  private A269359(final EratosthenesFactorization model) {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ONE;
      }
      if (n.isEven()) {
        return model.shift(self.a(model.shift(n.subtract(1), -1)).add(1), 1);
      }
      return model.shift(self.a(model.shift(n, -1).subtract(1)), 1).add(1);
    });
  }
}
