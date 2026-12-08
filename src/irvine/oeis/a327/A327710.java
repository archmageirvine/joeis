package irvine.oeis.a327;

import irvine.oeis.DistinctCompositionCounts;
import irvine.oeis.LambdaSequence;

/**
 * A327710 Number of compositions of n into distinct parts such that the difference between any two parts is at least two.
 * least two.
 * @author Gregory Morse
 */
public class A327710 extends LambdaSequence {

  /** Construct the sequence. */
  public A327710() {
    super(0, new DistinctCompositionCounts().arithmetic(1, 1, 2, false));
  }
}
