package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.GreedyMooreGrid;
import irvine.oeis.LambdaSequence;

/**
 * A292676 Least number of symbols required to fill a grid of size n X n row by row in the greedy way such that in any row or column or rectangular 6 X 6 block no symbol occurs twice.
 * @author Gregory Morse
 */
public class A292676 extends LambdaSequence {

  /** Construct the sequence. */
  public A292676() {
    super(1, n -> Z.valueOf(GreedyMooreGrid.colors(Math.toIntExact(n), 6)));
  }
}
