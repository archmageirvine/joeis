package irvine.oeis.a270;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.LuckySieve;

/**
 * A270197 Self-inverse permutation of natural numbers: a(1) = 1, for n even, a(n) = A269369(1+a(n/2)), for n odd, a(n) = 2*a(A269370(n)-1).
 * a(n) = 2*a(A269370(n)-1).
 * @author Gregory Morse
 */
public class A270197 extends CachedSequence {

  /** Construct the sequence. */
  public A270197() {
    this(new LuckySieve());
  }

  private A270197(final LuckySieve sieve) {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ONE;
      }
      return n.isEven() ? sieve.shift(self.a(n.divide2()).add(1), 1) : self.a(sieve.shift(n, -1).subtract(1)).multiply2();
    });
  }
}
