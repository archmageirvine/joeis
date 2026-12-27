package irvine.oeis.a324;

import irvine.math.graph.CyclicGraphCounts;
import irvine.oeis.LambdaSequence;

/**
 * A324464 Number of connected graphical necklaces with n vertices.
 * @author Gregory Morse
 */
public class A324464 extends LambdaSequence {

  /** Construct the sequence. */
  public A324464() {
    super(0, n -> CyclicGraphCounts.connectedNecklaces(Math.toIntExact(n)));
  }
}
