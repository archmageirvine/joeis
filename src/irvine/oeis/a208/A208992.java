package irvine.oeis.a208;

import irvine.math.group.BoundedDifferenceNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A208992 Number of n-bead necklaces labeled with numbers -7..7 not allowing reversal, with sum zero and first differences in -7..7.
 * @author Gregory Morse
 */
public class A208992 extends LambdaSequence {

  /** Construct the sequence. */
  public A208992() {
    super(1, new BoundedDifferenceNecklaces(7, false)::count);
  }
}
