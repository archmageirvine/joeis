package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A208820 Number of n-bead necklaces labeled with numbers -3..3 allowing reversal, with sum zero.
 * @author Gregory Morse
 */
public class A208820 extends LambdaSequence {

  /** Construct the sequence. */
  public A208820() {
    super(1, n -> NecklaceCounts.zeroSum(Math.toIntExact(n), 3, true));
  }
}
