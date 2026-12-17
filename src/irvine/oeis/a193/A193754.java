package irvine.oeis.a193;

import irvine.oeis.array.ModularNeighborAvoidance;
import irvine.oeis.triangle.ArraySelector;

/**
 * A193754 Number of nXnXn triangular 0..3 arrays with no element equal to the sum mod 4 of all its neighbors.
 * @author Gregory Morse
 */
public class A193754 extends ArraySelector {

  /** Construct the sequence. */
  public A193754() {
    super(1, new ModularNeighborAvoidance(ModularNeighborAvoidance.Board.TRIANGULAR), 1, n -> new int[] {n, 3});
  }
}
