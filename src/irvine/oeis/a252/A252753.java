package irvine.oeis.a252;

import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.SieveTree;

/**
 * A252753 Tree of Eratosthenes: a(0) = 1, a(1) = 2; after which, a(2n) = A250469(a(n)), a(2n+1) = 2 * a(n).
 * @author Gregory Morse
 */
public class A252753 extends CachedSequence {

  /** Construct the sequence. */
  public A252753() {
    this(new SieveTree(new EratosthenesFactorization()::shift));
  }

  private A252753(final SieveTree tree) {
    super(0, n -> tree.label(n, false));
  }
}
