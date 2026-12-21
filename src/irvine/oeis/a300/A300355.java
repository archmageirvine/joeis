package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.tree.EnrichedPTrees;

/**
 * A300355 Number of enriched p-trees of weight n with odd leaves.
 * @author Gregory Morse
 */
public class A300355 extends EnrichedPTrees {

  /** Construct the sequence. */
  public A300355() {
    super(0, k -> (k & 1) == 0 ? Z.ZERO : Z.ONE, false, false);
  }
}
