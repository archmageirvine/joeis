package irvine.oeis.a193;

import irvine.oeis.array.ModularNeighborAvoidance;
import irvine.oeis.triangle.ArraySelector;

/**
 * A193756 Number of nXnXn triangular 0..5 arrays with no element equal to the sum mod 6 of all its neighbors.
 * @author Gregory Morse
 */
public class A193756 extends ArraySelector {

  /** Construct the sequence. */
  public A193756() {
    super(1, new ModularNeighborAvoidance(ModularNeighborAvoidance.Board.TRIANGULAR), 1, n -> new int[] {n, 5});
  }
}
