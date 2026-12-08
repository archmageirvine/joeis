package irvine.oeis.a253;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.EratosthenesFactorization;
import irvine.oeis.SieveTree;

/**
 * A253556 Number of odd labels greater than 1 on the path from n to 1 in the tree of Eratosthenes.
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
