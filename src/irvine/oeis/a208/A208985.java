package irvine.oeis.a208;

import irvine.math.group.BoundedDifferenceNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A208985 Number of n-bead necklaces labeled with numbers -n..n not allowing reversal, with sum zero and first differences in -n..n.
 * @author Gregory Morse
 */
public class A208985 extends LambdaSequence {

  /** Construct the sequence. */
  public A208985() {
    super(1, n -> new BoundedDifferenceNecklaces(Math.toIntExact(n), false).count(n));
  }
}
