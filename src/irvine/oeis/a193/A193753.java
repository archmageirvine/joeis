package irvine.oeis.a193;

import irvine.oeis.array.ModularNeighborAvoidance;
import irvine.oeis.triangle.ArraySelector;

/**
 * A193753 Number of n X n X n triangular 0..2 arrays with no element equal to the sum mod 3 of all its neighbors.
 * @author Gregory Morse
 */
public class A193753 extends ArraySelector {

  /** Construct the sequence. */
  public A193753() {
    super(1, new ModularNeighborAvoidance(ModularNeighborAvoidance.Board.TRIANGULAR), 1, n -> new int[] {n, 2});
  }
}
