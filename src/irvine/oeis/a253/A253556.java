package irvine.oeis.a253;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.SieveTree;

/**
 * A253556 a(1) = 0; after which, a(2n) = a(n), a(2n+1) = 1 + a(A250470(n)).
 * @author Gregory Morse
 */
public class A253556 extends CachedSequence {

  /** Construct the sequence. */
  public A253556() {
    this(new SieveTree(new EratosthenesFactorization()::shift));
  }

  private A253556(final SieveTree tree) {
    super(1, n -> {
      final Z index = tree.index(n, false);
      return Z.valueOf(index.bitLength() - index.bitCount());
    });
  }
}
