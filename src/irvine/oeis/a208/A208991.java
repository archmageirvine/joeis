package irvine.oeis.a208;

import irvine.math.group.BoundedDifferenceNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A208991 Number of n-bead necklaces labeled with numbers -6..6 not allowing reversal, with sum zero and first differences in -6..6.
 * @author Gregory Morse
 */
public class A208991 extends LambdaSequence {

  /** Construct the sequence. */
  public A208991() {
    super(1, new BoundedDifferenceNecklaces(6, false)::count);
  }
}
