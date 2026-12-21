package irvine.oeis.a300;

import irvine.math.z.Z;
import irvine.oeis.tree.EnrichedPTrees;

/**
 * A300440 Number of odd strict trees of weight n (all outdegrees are odd).
 * @author Gregory Morse
 */
public class A300440 extends EnrichedPTrees {

  /** Construct the sequence. */
  public A300440() {
    super(1, k -> Z.ONE, true, true);
  }
}
