package irvine.oeis.a253;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.SieveTree;

/**
 * A253555 a(1) = 0, a(2n) = 1 + a(n), a(2n+1) = 1 + a(A250470(2n+1)); also binary width of terms of A252754 and A252756.
 * A252756.
 * @author Gregory Morse
 */
public class A253555 extends CachedSequence {

  /** Construct the sequence. */
  public A253555() {
    this(new SieveTree(new EratosthenesFactorization()::shift));
  }

  private A253555(final SieveTree tree) {
    super(1, n -> Z.valueOf(tree.index(n, false).bitLength()));
  }
}
