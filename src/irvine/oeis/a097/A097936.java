package irvine.oeis.a097;

import irvine.math.function.Functions;
import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A097936 Total number of parts in all compositions of n into distinct odd parts.
 * @author Gregory Morse
 */
public class A097936 extends LambdaSequence {

  /** Construct the sequence. */
  public A097936() {
    super(1, new DistinctCompositionCounts().arithmetic(1, 2, 1, false, k -> Functions.FACTORIAL.z(k).multiply(k)));
  }
}
