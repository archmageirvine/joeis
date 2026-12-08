package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.LuckySieve;
import irvine.oeis.LudicSieve;

/**
 * A260741 Permutation of natural numbers: a(1) = 1, for n &gt; 1: a(n) = A255127(A260438(n), a(A260439(n))).
 * @author Gregory Morse
 */
public class A260741 extends CachedSequence {

  /** Construct the sequence. */
  public A260741() {
    this(new LuckySieve(), new LudicSieve());
  }

  private A260741(final LuckySieve sieve, final LudicSieve ludic) {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ONE;
      }
      final Z[] rc = sieve.shiftedPosition(n);
      return ludic.a(rc[0].intValueExact(), self.a(rc[1]));
    });
  }
}
