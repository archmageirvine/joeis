package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;
import irvine.oeis.CompositionParts;

/**
 * A354582 Number of distinct contiguous constant subsequences (or partial runs) in the k-th composition in standard order.
 * @author Gregory Morse
 */
public class A354582 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A354582() {
    super(0, 0, p -> Z.valueOf(CompositionParts.partialRuns(p, false)));
  }
}
