package irvine.oeis.a323;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.ToroidalArrayCounts;

/**
 * A323867 Number of aperiodic arrays of positive integers summing to n.
 * @author Gregory Morse
 */
public class A323867 extends LambdaSequence {

  /** Construct the sequence. */
  public A323867() {
    super(0, n -> ToroidalArrayCounts.positive(Math.toIntExact(n), true, false));
  }
}
