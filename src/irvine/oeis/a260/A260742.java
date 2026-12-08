package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.LuckySieve;
import irvine.oeis.LudicSieve;

/**
 * A260742 Permutation of natural numbers: a(1) = 1, for n &gt; 1: a(n) = A255551(A260738(n), a(A260739(n))).
 * @author Gregory Morse
 */
public class A260742 extends CachedSequence {

  /** Construct the sequence. */
  public A260742() {
    this(new LuckySieve(), new LudicSieve());
  }

  private A260742(final LuckySieve sieve, final LudicSieve ludic) {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ONE;
      }
      final Z[] rc = ludic.position(n);
      return sieve.shiftedEntry(rc[0].intValueExact(), self.a(rc[1]));
    });
  }
}
