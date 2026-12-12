package irvine.oeis.a209;

import irvine.math.group.BoundedDifferenceNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A209026 Number of n-bead necklaces labeled with numbers -2..2 allowing reversal, with sum zero and first differences in -2..2.
 * @author Gregory Morse
 */
public class A209026 extends LambdaSequence {

  /** Construct the sequence. */
  public A209026() {
    super(1, new BoundedDifferenceNecklaces(2, true)::count);
  }
}
