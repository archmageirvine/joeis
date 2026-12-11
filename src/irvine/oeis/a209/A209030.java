package irvine.oeis.a209;

import irvine.math.group.BoundedDifferenceNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A209030 Number of n-bead necklaces labeled with numbers -6..6 allowing reversal, with sum zero and first differences in -6..6.
 * @author Gregory Morse
 */
public class A209030 extends LambdaSequence {

  /** Construct the sequence. */
  public A209030() {
    super(1, new BoundedDifferenceNecklaces(6, true)::count);
  }
}
