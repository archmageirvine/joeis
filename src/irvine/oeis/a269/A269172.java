package irvine.oeis.a269;

import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LudicSieve;
import irvine.oeis.SieveTree;

/**
 * A269172 Permutation of natural numbers: a(1) = 1, a(2n) = 2*a(n), a(2n+1) = A250469(a(A269380(2n+1))).
 * @author Gregory Morse
 */
public class A269172 extends CachedSequence {

  /** Construct the sequence. */
  public A269172() {
    this(new SieveTree(new EratosthenesFactorization()::shift), new SieveTree(new LudicSieve()::shift));
  }

  private A269172(final SieveTree tree, final SieveTree ludic) {
    super(1, n -> tree.label(ludic.index(n, false), false));
  }
}
