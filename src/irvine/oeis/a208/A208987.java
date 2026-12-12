package irvine.oeis.a208;

import irvine.math.group.BoundedDifferenceNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A208987 Number of n-bead necklaces labeled with numbers -2..2 not allowing reversal, with sum zero and first differences in -2..2.
 * @author Gregory Morse
 */
public class A208987 extends LambdaSequence {

  /** Construct the sequence. */
  public A208987() {
    super(1, new BoundedDifferenceNecklaces(2, false)::count);
  }
}
