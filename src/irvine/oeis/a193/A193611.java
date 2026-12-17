package irvine.oeis.a193;

import irvine.oeis.array.ModularNeighborAvoidance;
import irvine.oeis.triangle.ArraySelector;

/**
 * A193611 Number of n X n symmetric 0..4 arrays with no element equal to the sum mod 5 of all its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A193611 extends ArraySelector {

  /** Construct the sequence. */
  public A193611() {
    super(1, new ModularNeighborAvoidance(ModularNeighborAvoidance.Board.SYMMETRIC), 1, n -> new int[] {n, 4});
  }
}
