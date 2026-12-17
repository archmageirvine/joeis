package irvine.oeis.a194;

import irvine.oeis.array.ModularNeighborAvoidance;
import irvine.oeis.triangle.ArraySelector;

/**
 * A194503 Number of lower triangles of an n X n 0..6 array with each element unequal to the sum mod 7 of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A194503 extends ArraySelector {

  /** Construct the sequence. */
  public A194503() {
    super(1, new ModularNeighborAvoidance(ModularNeighborAvoidance.Board.LOWER), 1, n -> new int[] {n, 6});
  }
}
