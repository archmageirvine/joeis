package irvine.oeis.a208;

import irvine.math.group.BoundedDifferenceNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A208990 Number of n-bead necklaces labeled with numbers -5..5 not allowing reversal, with sum zero and first differences in -5..5.
 * @author Gregory Morse
 */
public class A208990 extends LambdaSequence {

  /** Construct the sequence. */
  public A208990() {
    super(1, new BoundedDifferenceNecklaces(5, false)::count);
  }
}
