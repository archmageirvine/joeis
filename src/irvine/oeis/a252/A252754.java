package irvine.oeis.a252;

import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.SieveTree;

/**
 * A252754 Inverse of "Tree of Eratosthenes" permutation: a(1) = 0, after which, a(2n) = 1 + 2*a(n), a(2n+1) = 2 * a(A268674(2n+1)).
 * a(A268674(2n+1)).
 * @author Gregory Morse
 */
public class A252754 extends CachedSequence {

  /** Construct the sequence. */
  public A252754() {
    this(new SieveTree(new EratosthenesFactorization()::shift));
  }

  private A252754(final SieveTree tree) {
    super(1, n -> tree.index(n, false));
  }
}
