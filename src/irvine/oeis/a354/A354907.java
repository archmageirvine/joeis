package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A354907 Number of distinct sums of contiguous constant subsequences (partial runs) of the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A354907 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A354907() {
    super(0, 0, p -> Z.valueOf(CompositionParts.partialRuns(p, true)));
  }
}
