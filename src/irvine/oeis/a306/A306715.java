package irvine.oeis.a306;

import irvine.math.graph.CyclicGraphCounts;
import irvine.oeis.LambdaSequence;

/**
 * A306715 Number of graphical necklaces with n vertices and distinct rotations.
 * @author Gregory Morse
 */
public class A306715 extends LambdaSequence {

  /** Construct the sequence. */
  public A306715() {
    super(1, n -> CyclicGraphCounts.aperiodic(Math.toIntExact(n), false).divide(n));
  }
}
