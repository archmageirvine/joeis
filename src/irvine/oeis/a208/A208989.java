package irvine.oeis.a208;

import irvine.math.group.BoundedDifferenceNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A208989 Number of n-bead necklaces labeled with numbers -4..4 not allowing reversal, with sum zero and first differences in -4..4.
 * @author Gregory Morse
 */
public class A208989 extends LambdaSequence {

  /** Construct the sequence. */
  public A208989() {
    super(1, new BoundedDifferenceNecklaces(4, false)::count);
  }
}
