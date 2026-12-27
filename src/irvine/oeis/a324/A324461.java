package irvine.oeis.a324;

import irvine.math.graph.CyclicGraphCounts;
import irvine.oeis.LambdaSequence;

/**
 * A324461 Number of simple graphs with n vertices and distinct rotations.
 * @author Gregory Morse
 */
public class A324461 extends LambdaSequence {

  /** Construct the sequence. */
  public A324461() {
    super(0, n -> CyclicGraphCounts.aperiodic(Math.toIntExact(n), false));
  }
}
