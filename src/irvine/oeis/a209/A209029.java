package irvine.oeis.a209;

import irvine.math.group.BoundedDifferenceNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A209029 Number of n-bead necklaces labeled with numbers -5..5 allowing reversal, with sum zero and first differences in -5..5.
 * @author Gregory Morse
 */
public class A209029 extends LambdaSequence {

  /** Construct the sequence. */
  public A209029() {
    super(1, new BoundedDifferenceNecklaces(5, true)::count);
  }
}
