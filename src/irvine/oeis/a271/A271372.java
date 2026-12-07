package irvine.oeis.a271;

import irvine.math.function.Functions;
import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A271372 Total number of inversions in all compositions of n into distinct parts.
 * @author Gregory Morse
 */
public class A271372 extends LambdaSequence {

  /** Construct the sequence. */
  public A271372() {
    super(0, new DistinctCompositionCounts().byLength(k -> Functions.FACTORIAL.z(k).multiply(k).multiply(k - 1).divide(4)));
  }
}
