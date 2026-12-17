package irvine.oeis.a194;

import irvine.oeis.array.ModularNeighborAvoidance;

/**
 * A194505 T(n,k)=Number of lower triangles of an n X n 0..k array with each element unequal to the sum mod k+1 of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A194505 extends ModularNeighborAvoidance {

  /** Construct the sequence. */
  public A194505() {
    super(Board.LOWER);
  }
}
