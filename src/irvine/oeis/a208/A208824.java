package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A208824 Number of n-bead necklaces labeled with numbers -7..7 allowing reversal, with sum zero.
 * @author Gregory Morse
 */
public class A208824 extends LambdaSequence {

  /** Construct the sequence. */
  public A208824() {
    super(1, n -> NecklaceCounts.zeroSum(Math.toIntExact(n), 7, true));
  }
}
