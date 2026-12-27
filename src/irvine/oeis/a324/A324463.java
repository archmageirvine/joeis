package irvine.oeis.a324;

import irvine.math.graph.CyclicGraphCounts;
import irvine.oeis.LambdaSequence;

/**
 * A324463 Number of graphical necklaces covering n vertices.
 * @author Gregory Morse
 */
public class A324463 extends LambdaSequence {

  /** Construct the sequence. */
  public A324463() {
    super(0, n -> CyclicGraphCounts.coveringNecklaces(Math.toIntExact(n)));
  }
}
