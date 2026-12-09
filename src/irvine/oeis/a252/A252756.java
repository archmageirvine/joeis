package irvine.oeis.a252;

import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.SieveTree;

/**
 * A252756 Permutation of nonnegative integers: a(1) = 0, a(2) = 1, a(2n) = 2*a(n), a(2n+1) = 1 + 2*a(A250470(2n+1)).
 * 2*a(A250470(2n+1)).
 * @author Gregory Morse
 */
public class A252756 extends CachedSequence {

  /** Construct the sequence. */
  public A252756() {
    this(new SieveTree(new EratosthenesFactorization()::shift));
  }

  private A252756(final SieveTree tree) {
    super(1, n -> tree.index(n, true));
  }
}
