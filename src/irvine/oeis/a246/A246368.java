package irvine.oeis.a246;

import irvine.oeis.CachedSequence;
import irvine.oeis.a005.DoudnaTree;
import irvine.oeis.a227.A227413;

/**
 * A246368 Permutation of natural numbers: a(n) = A227413(A005941(n)).
 * @author Gregory Morse
 */
public class A246368 extends CachedSequence {

  /** Construct the sequence. */
  public A246368() {
    this(new A227413());
  }

  private A246368(final A227413 inverse) {
    super(1, n -> inverse.a(DoudnaTree.rank(n).add(1)));
  }
}
