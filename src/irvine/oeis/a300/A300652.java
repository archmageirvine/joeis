package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.tree.EnrichedPTrees;

/**
 * A300652 Number of enriched p-trees of weight 2n + 1 in which all outdegrees and all leaves are odd.
 * @author Gregory Morse
 */
public class A300652 extends FilterSequence {

  /** Construct the sequence. */
  public A300652() {
    super(0, new EnrichedPTrees(1, k -> (k & 1) == 1 ? Z.ONE : Z.ZERO, false, true), NONZERO);
  }
}
