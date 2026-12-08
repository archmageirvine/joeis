package irvine.oeis.a252;

import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.SieveTree;

/**
 * A252755 Tree of Eratosthenes, mirrored: a(0) = 1, a(1) = 2; after which, a(2n) = 2*a(n), a(2n+1) = A250469(a(n)).
 * @author Gregory Morse
 */
public class A252755 extends CachedSequence {

  /** Construct the sequence. */
  public A252755() {
    this(new SieveTree(new EratosthenesFactorization()::shift));
  }

  private A252755(final SieveTree tree) {
    super(0, n -> tree.label(n, true));
  }
}
