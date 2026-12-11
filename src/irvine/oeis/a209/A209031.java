package irvine.oeis.a209;

import irvine.math.group.BoundedDifferenceNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A209031 Number of n-bead necklaces labeled with numbers -7..7 allowing reversal, with sum zero and first differences in -7..7.
 * @author Gregory Morse
 */
public class A209031 extends LambdaSequence {

  /** Construct the sequence. */
  public A209031() {
    super(1, new BoundedDifferenceNecklaces(7, true)::count);
  }
}
