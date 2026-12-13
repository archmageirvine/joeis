package irvine.oeis.a183;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A183402 T(n,k)=Half the number of nXk binary arrays with no element equal to a strict majority of its diagonal and antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A183402 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A183402() {
    super(2, Directions.BOTH_DIAGONALS, true, 0);
  }
}
