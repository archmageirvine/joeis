package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;

/**
 * A269867 Self-inverse permutation of natural numbers: a(1) = 1, for even n, a(n) = A250469(1+a(n/2)), for odd n, a(n) = 2*a(A268674(n)-1).
 * a(n) = 2*a(A268674(n)-1).
 * @author Gregory Morse
 */
public class A269867 extends CachedSequence {

  /** Construct the sequence. */
  public A269867() {
    this(new EratosthenesFactorization());
  }

  private A269867(final EratosthenesFactorization model) {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ONE;
      }
      return n.isEven() ? model.shift(self.a(n.divide2()).add(1), 1)
        : self.a(model.shift(n, -1).subtract(1)).multiply2();
    });
  }
}
