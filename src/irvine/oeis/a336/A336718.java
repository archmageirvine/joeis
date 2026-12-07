package irvine.oeis.a336;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A336718 Total number of left-to-right maxima in all compositions of n into distinct parts.
 * @author Gregory Morse
 */
public class A336718 extends LambdaSequence {

  /** Construct the sequence. */
  public A336718() {
    super(0, new DistinctCompositionCounts().byLength(DistinctCompositionCounts::records));
  }
}
