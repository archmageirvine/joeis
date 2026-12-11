package irvine.oeis.a208;

import irvine.math.group.NecklaceCounts;
import irvine.oeis.LambdaSequence;

/**
 * A208590 Number of n-bead necklaces labeled with numbers -n..n not allowing reversal, with sum zero.
 * @author Gregory Morse
 */
public class A208590 extends LambdaSequence {

  /** Construct the sequence. */
  public A208590() {
    super(1, n -> NecklaceCounts.zeroSum(Math.toIntExact(n), Math.toIntExact(n), false));
  }
}
