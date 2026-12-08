package irvine.oeis.a246;

import irvine.oeis.a005.DoudnaTree;
import irvine.oeis.a227.A227413;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A246366 Permutation of natural numbers: a(n) = A005941(A227413(n)).
 * @author Gregory Morse
 */
public class A246366 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A246366() {
    super(1, new A227413(), v -> DoudnaTree.rank(v).add(1));
  }
}
