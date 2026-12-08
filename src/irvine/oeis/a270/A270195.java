package irvine.oeis.a270;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.LuckySieve;

/**
 * A270195 Permutation of natural numbers: a(1) = 1, a(2n) = 2*a(n), a(2n+1) = A269369(1+a(n)).
 * @author Gregory Morse
 */
public class A270195 extends CachedSequence {

  /** Construct the sequence. */
  public A270195() {
    this(new LuckySieve());
  }

  private A270195(final LuckySieve sieve) {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ONE;
      }
      final Z parent = self.a(n.divide2());
      return n.isEven() ? parent.multiply2() : sieve.shift(parent.add(1), 1);
    });
  }
}
