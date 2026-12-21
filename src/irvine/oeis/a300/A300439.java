package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.tree.EnrichedPTrees;

/**
 * A300439 Number of odd enriched p-trees of weight n (all outdegrees are odd).
 * @author Gregory Morse
 */
public class A300439 extends EnrichedPTrees {

  /** Construct the sequence. */
  public A300439() {
    super(1, k -> Z.ONE, false, true);
  }
}
