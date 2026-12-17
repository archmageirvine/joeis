package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221505 Number of nX3 arrays of occupancy after each element moves to some horizontal, diagonal or antidiagonal neighbor, without consecutive moves in the same direction.
 * @author Gregory Morse
 */
public class A221505 extends ArraySelector {

  /** Construct the sequence. */
  public A221505() {
    super(1, new TurnRestrictedOccupancies(false, true, true, false, false, true, true), 1, 1, n -> new int[] {n, 3}, true);
  }
}
