package irvine.oeis.a270;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.LuckySieve;

/**
 * A270196 Permutation of natural numbers: a(1) = 1, a(2n) = 2*a(n), a(A269369(1+n)) = 1 + 2*a(n).
 * @author Gregory Morse
 */
public class A270196 extends CachedSequence {

  /** Construct the sequence. */
  public A270196() {
    this(new LuckySieve());
  }

  private A270196(final LuckySieve sieve) {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ONE;
      }
      return n.isEven() ? self.a(n.divide2()).multiply2() : self.a(sieve.shift(n, -1).subtract(1)).multiply2().add(1);
    });
  }
}
