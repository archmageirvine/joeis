package irvine.oeis.a253;

import irvine.oeis.a005.A005940;
import irvine.oeis.a005.DoudnaTree;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A253791 Permutation of natural numbers: a(n) = A244153(A005940(n+1)).
 * @author Gregory Morse
 */
public class A253791 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A253791() {
    super(0, new A005940(), v -> DoudnaTree.rank(v.multiply2().subtract(1)).divide2());
  }
}
