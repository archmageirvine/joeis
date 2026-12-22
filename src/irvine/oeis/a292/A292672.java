package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.GreedyMooreGrid;
import irvine.oeis.LambdaSequence;

/**
 * A292672 Least number of symbols required to fill a grid of size n X n row by row in the greedy way such that in any row or column or rectangular 2 X 2 block no symbol occurs twice.
 * @author Gregory Morse
 */
public class A292672 extends LambdaSequence {

  /** Construct the sequence. */
  public A292672() {
    super(1, n -> Z.valueOf(GreedyMooreGrid.colors(Math.toIntExact(n), 2)));
  }
}
