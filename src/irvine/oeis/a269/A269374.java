package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.LuckySieve;

/**
 * A269374 Permutation of natural numbers: a(1) = 1, a(n) = A255551(A001511(n), a(A003602(n))) - 1.
 * @author Gregory Morse
 */
public class A269374 extends CachedSequence {

  /** Construct the sequence. */
  public A269374() {
    this(new LuckySieve());
  }

  private A269374(final LuckySieve sieve) {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ONE;
      }
      final int exponent = n.getLowestSetBit();
      return sieve.shiftedEntry(exponent + 1, self.a(n.shiftRight(exponent).add(1).divide2())).subtract(1);
    });
  }
}
