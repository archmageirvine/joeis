package irvine.oeis.a194;

import irvine.oeis.array.ModularNeighborAvoidance;
import irvine.oeis.triangle.ArraySelector;

/**
 * A194499 Number of lower triangles of an n X n 0..2 array with each element unequal to the sum mod 3 of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A194499 extends ArraySelector {

  /** Construct the sequence. */
  public A194499() {
    super(1, new ModularNeighborAvoidance(ModularNeighborAvoidance.Board.LOWER), 1, n -> new int[] {n, 2});
  }
}
