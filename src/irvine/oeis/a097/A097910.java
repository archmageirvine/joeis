package irvine.oeis.a097;

import irvine.math.function.Functions;
import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A097910 Number of parts in all compositions of n into distinct parts.
 * @author Gregory Morse
 */
public class A097910 extends LambdaSequence {

  /** Construct the sequence. */
  public A097910() {
    super(1, new DistinctCompositionCounts().byLength(k -> Functions.FACTORIAL.z(k).multiply(k)));
  }
}
