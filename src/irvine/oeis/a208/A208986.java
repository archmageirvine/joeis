package irvine.oeis.a208;

import irvine.math.group.BoundedDifferenceNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A208986 Number of n-bead necklaces labeled with numbers -1..1 not allowing reversal, with sum zero and first differences in -1..1.
 * @author Gregory Morse
 */
public class A208986 extends LambdaSequence {

  /** Construct the sequence. */
  public A208986() {
    super(1, new BoundedDifferenceNecklaces(1, false)::count);
  }
}
