package irvine.oeis.a194;

import irvine.oeis.array.ModularNeighborAvoidance;
import irvine.oeis.triangle.ArraySelector;

/**
 * A194501 Number of lower triangles of an n X n 0..4 array with each element unequal to the sum mod 5 of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A194501 extends ArraySelector {

  /** Construct the sequence. */
  public A194501() {
    super(1, new ModularNeighborAvoidance(ModularNeighborAvoidance.Board.LOWER), 1, n -> new int[] {n, 4});
  }
}
