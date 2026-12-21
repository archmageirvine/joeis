package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.GreedyMooreGrid;
import irvine.oeis.LambdaSequence;

/**
 * A292677 Least number of symbols required to fill a grid of size n X n row by row in the greedy way such that in no row or column or 7 X 7 square any symbol occurs twice.
 * @author Gregory Morse
 */
public class A292677 extends LambdaSequence {

  /** Construct the sequence. */
  public A292677() {
    super(1, n -> Z.valueOf(GreedyMooreGrid.colors(Math.toIntExact(n), 7)));
  }
}
