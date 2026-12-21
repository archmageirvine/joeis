package irvine.oeis.a318;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.tree.EnrichedPTrees;

/**
 * A318485 Number of p-trees of weight 2n + 1 in which all outdegrees are odd.
 * @author Gregory Morse
 */
public class A318485 extends FilterSequence {

  /** Construct the sequence. */
  public A318485() {
    super(0, new EnrichedPTrees(1, k -> k == 1 ? Z.ONE : Z.ZERO, false, true), NONZERO);
  }
}
