package irvine.oeis.a194;

import irvine.oeis.array.ModularNeighborAvoidance;
import irvine.oeis.triangle.ArraySelector;

/**
 * A194504 Number of lower triangles of an n X n 0..7 array with each element unequal to the sum mod 8 of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A194504 extends ArraySelector {

  /** Construct the sequence. */
  public A194504() {
    super(1, new ModularNeighborAvoidance(ModularNeighborAvoidance.Board.LOWER), 1, n -> new int[] {n, 7});
  }
}
