package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A208817 Number of n-bead necklaces labeled with numbers -n..n allowing reversal, with sum zero.
 * @author Gregory Morse
 */
public class A208817 extends LambdaSequence {

  /** Construct the sequence. */
  public A208817() {
    super(1, n -> NecklaceCounts.zeroSum(Math.toIntExact(n), Math.toIntExact(n), true));
  }
}
