package irvine.oeis.a292;

import irvine.math.z.Z;
import irvine.oeis.GreedyMooreGrid;
import irvine.oeis.LambdaSequence;

/**
 * A292670 Least number of symbols required to fill a grid of size n^2 X n^2 row by row in the greedy way such that in no row or column or n X n square any symbol occurs twice.
 * @author Gregory Morse
 */
public class A292670 extends LambdaSequence {

  /** Construct the sequence. */
  public A292670() {
    super(1, n -> Z.valueOf(GreedyMooreGrid.colors(Math.toIntExact(Math.multiplyExact(n, n)),
            Math.toIntExact(n))));
  }
}
