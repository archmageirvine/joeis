package irvine.oeis.a208;

import irvine.math.group.BoundedDifferenceNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A208988 Number of n-bead necklaces labeled with numbers -3..3 not allowing reversal, with sum zero and first differences in -3..3.
 * @author Gregory Morse
 */
public class A208988 extends LambdaSequence {

  /** Construct the sequence. */
  public A208988() {
    super(1, new BoundedDifferenceNecklaces(3, false)::count);
  }
}
