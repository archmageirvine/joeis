package irvine.oeis.a209;

import irvine.math.group.BoundedDifferenceNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A209027 Number of n-bead necklaces labeled with numbers -3..3 allowing reversal, with sum zero and first differences in -3..3.
 * @author Gregory Morse
 */
public class A209027 extends LambdaSequence {

  /** Construct the sequence. */
  public A209027() {
    super(1, new BoundedDifferenceNecklaces(3, true)::count);
  }
}
