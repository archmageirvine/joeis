package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A208819 Number of n-bead necklaces labeled with numbers -2..2 allowing reversal, with sum zero.
 * @author Gregory Morse
 */
public class A208819 extends LambdaSequence {

  /** Construct the sequence. */
  public A208819() {
    super(1, n -> NecklaceCounts.zeroSum(Math.toIntExact(n), 2, true));
  }
}
