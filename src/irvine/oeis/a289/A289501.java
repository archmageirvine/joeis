package irvine.oeis.a289;

import irvine.math.z.Z;
import irvine.oeis.tree.EnrichedPTrees;

/**
 * A289501 Number of enriched p-trees of weight n.
 * @author Gregory Morse
 */
public class A289501 extends EnrichedPTrees {

  /** Construct the sequence. */
  public A289501() {
    super(0, k -> Z.ONE, false, false);
  }
}
