package irvine.oeis.a324;

import irvine.math.graph.CyclicGraphCounts;
import irvine.oeis.LambdaSequence;

/**
 * A324462 Number of simple graphs covering n vertices with distinct rotations.
 * @author Gregory Morse
 */
public class A324462 extends LambdaSequence {

  /** Construct the sequence. */
  public A324462() {
    super(0, n -> CyclicGraphCounts.aperiodic(Math.toIntExact(n), true));
  }
}
