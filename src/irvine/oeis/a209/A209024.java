package irvine.oeis.a209;

import irvine.math.group.BoundedDifferenceNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A209024 Number of n-bead necklaces labeled with numbers -n..n allowing reversal, with sum zero and first differences in -n..n.
 * @author Gregory Morse
 */
public class A209024 extends LambdaSequence {

  /** Construct the sequence. */
  public A209024() {
    super(1, n -> new BoundedDifferenceNecklaces(Math.toIntExact(n), true).count(n));
  }
}
