package irvine.oeis.a324;

import irvine.oeis.CachedSequence;
import irvine.oeis.a005.DoudnaTree;

/**
 * A324100 A000120-deficiency of n permuted by A156552: a(n) = A192895(A156552(n)).
 * @author Gregory Morse
 */
public class A324100 extends CachedSequence {

  /** Construct the sequence. */
  public A324100() {
    super(2, n -> BitCountDeficiency.of(DoudnaTree.rank(n)));
  }
}
