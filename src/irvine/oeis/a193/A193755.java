package irvine.oeis.a193;

import irvine.oeis.array.ModularNeighborAvoidance;
import irvine.oeis.triangle.ArraySelector;

/**
 * A193755 Number of nXnXn triangular 0..4 arrays with no element equal to the sum mod 5 of all its neighbors.
 * @author Gregory Morse
 */
public class A193755 extends ArraySelector {

  /** Construct the sequence. */
  public A193755() {
    super(1, new ModularNeighborAvoidance(ModularNeighborAvoidance.Board.TRIANGULAR), 1, n -> new int[] {n, 4});
  }
}
