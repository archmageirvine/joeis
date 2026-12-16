package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;

/**
 * A198654 T(n,k)=Number of nXk 0..6 arrays with values 0..6 introduced in row major order and each element equal to at least one horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A198654 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A198654() {
    super(7, Degree.POSITIVE, false, 1);
  }
}
