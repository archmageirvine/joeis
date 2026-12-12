package irvine.oeis.a209;

import irvine.math.group.BoundedDifferenceNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A209028 Number of n-bead necklaces labeled with numbers -4..4 allowing reversal, with sum zero and first differences in -4..4.
 * @author Gregory Morse
 */
public class A209028 extends LambdaSequence {

  /** Construct the sequence. */
  public A209028() {
    super(1, new BoundedDifferenceNecklaces(4, true)::count);
  }
}
