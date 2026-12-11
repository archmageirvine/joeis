package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A208594 Number of n-bead necklaces labeled with numbers -5..5 not allowing reversal, with sum zero.
 * @author Gregory Morse
 */
public class A208594 extends LambdaSequence {

  /** Construct the sequence. */
  public A208594() {
    super(1, n -> NecklaceCounts.zeroSum(Math.toIntExact(n), 5, false));
  }
}
