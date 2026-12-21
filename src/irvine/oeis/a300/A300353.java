package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.tree.EnrichedPTrees;

/**
 * A300353 Number of strict trees of weight n with odd leaves.
 * @author Gregory Morse
 */
public class A300353 extends EnrichedPTrees {

  /** Construct the sequence. */
  public A300353() {
    super(0, k -> (k & 1) == 0 ? Z.ZERO : Z.ONE, true, false);
  }
}
