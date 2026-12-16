package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;

/**
 * A198708 T(n,k) = Number of n X k 0..4 arrays with values 0..4 introduced in row major order and each element equal to at least one horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A198708 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A198708() {
    super(5, Degree.POSITIVE, false, 1);
  }
}
