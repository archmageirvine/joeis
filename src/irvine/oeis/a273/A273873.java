package irvine.oeis.a273;

import irvine.math.z.Z;
import irvine.oeis.tree.EnrichedPTrees;

/**
 * A273873 Number of strict trees of weight n.
 * @author Gregory Morse
 */
public class A273873 extends EnrichedPTrees {

  /** Construct the sequence. */
  public A273873() {
    super(1, k -> Z.ONE, true, false);
  }
}
