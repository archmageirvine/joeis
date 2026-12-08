package irvine.oeis.a269;

import irvine.oeis.CachedSequence;

/**
 * A269358 Permutation of natural numbers: a(1) = 1, a(2n) = 2*a(n), a(2n+1) = A268674(A269379(2n+1)).
 * @author Gregory Morse
 */
public class A269358 extends CachedSequence {

  /** Construct the sequence. */
  public A269358() {
    this(new A269356());
  }

  private A269358(final A269356 odd) {
    super(1, n -> {
      final int zeros = n.getLowestSetBit();
      return odd.a(n.shiftRight(zeros)).shiftLeft(zeros);
    });
  }
}
