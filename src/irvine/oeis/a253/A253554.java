package irvine.oeis.a253;

import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.SieveTree;

/**
 * A253554 a(1) = 1, a(2n) = n, a(2n+1) = A250470(2n+1).
 * @author Gregory Morse
 */
public class A253554 extends CachedSequence {

  /** Construct the sequence. */
  public A253554() {
    this(new SieveTree(new EratosthenesFactorization()::shift));
  }

  private A253554(final SieveTree tree) {
    super(1, tree::parent);
  }
}
