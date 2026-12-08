package irvine.oeis.a269;

import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.LudicSieve;
import irvine.oeis.SieveTree;

/**
 * A269171 Permutation of natural numbers: a(1) = 1, a(2n) = 2*a(n), a(2n+1) = A269379(a(A268674(2n+1))).
 * @author Gregory Morse
 */
public class A269171 extends CachedSequence {

  /** Construct the sequence. */
  public A269171() {
    this(new SieveTree(new EratosthenesFactorization()::shift), new SieveTree(new LudicSieve()::shift));
  }

  private A269171(final SieveTree tree, final SieveTree ludic) {
    super(1, n -> ludic.label(tree.index(n, false), false));
  }
}
