package irvine.oeis.a080;

import irvine.oeis.CatalanTreeRanks;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A080295 A014486-index of the branch-reduced binomial-mod-2 binary trees.
 * @author Gregory Morse
 */
public class A080295 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A080295() {
    super(0, new A080293(), CatalanTreeRanks::rank);
  }
}
