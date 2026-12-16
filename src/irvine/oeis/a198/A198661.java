package irvine.oeis.a198;

import irvine.oeis.NeighborDegreeArray;

/**
 * A198661 T(n,k)=Number of nXk 0..7 arrays with values 0..7 introduced in row major order and each element equal to at least one horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A198661 extends NeighborDegreeArray {

  /** Construct the sequence. */
  public A198661() {
    super(8, Degree.POSITIVE, false, 1);
  }
}
