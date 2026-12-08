package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.LuckySieve;

/**
 * A269373 Permutation of natural numbers: a(1) = 1, a(n) = A000079(A260438(n+1)-1) * ((2 * a(A260439(n+1))) - 1).
 * @author Gregory Morse
 */
public class A269373 extends CachedSequence {

  /** Construct the sequence. */
  public A269373() {
    this(new LuckySieve());
  }

  private A269373(final LuckySieve sieve) {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ONE;
      }
      final Z[] rc = sieve.shiftedPosition(n.add(1));
      return self.a(rc[1]).multiply2().subtract(1).shiftLeft(rc[0].intValueExact() - 1);
    });
  }
}
