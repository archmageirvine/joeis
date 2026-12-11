package irvine.oeis.a209;

import irvine.math.group.BoundedDifferenceNecklaces;
import irvine.oeis.LambdaSequence;

/**
 * A209025 Number of n-bead necklaces labeled with numbers -1..1 allowing reversal, with sum zero and first differences in -1..1.
 * @author Gregory Morse
 */
public class A209025 extends LambdaSequence {

  /** Construct the sequence. */
  public A209025() {
    super(1, new BoundedDifferenceNecklaces(1, true)::count);
  }
}
