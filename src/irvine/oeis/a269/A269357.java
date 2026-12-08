package irvine.oeis.a269;

import irvine.oeis.CachedSequence;

/**
 * A269357 Permutation of natural numbers: a(1) = 1, a(2n) = 2*a(n), a(2n+1) = A269380(A250469(2n+1)).
 * @author Gregory Morse
 */
public class A269357 extends CachedSequence {

  /** Construct the sequence. */
  public A269357() {
    this(new A269355());
  }

  private A269357(final A269355 odd) {
    super(1, n -> {
      final int zeros = n.getLowestSetBit();
      return odd.a(n.shiftRight(zeros)).shiftLeft(zeros);
    });
  }
}
