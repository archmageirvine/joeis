package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221691 Number of nX5 arrays of occupancy after each element stays put or moves to some horizontal or antidiagonal neighbor, without consecutive moves in the same direction.
 * @author Gregory Morse
 */
public class A221691 extends ArraySelector {

  /** Construct the sequence. */
  public A221691() {
    super(1, new TurnRestrictedOccupancies(false, false, true, true, false, true, true), 1, 1, n -> new int[] {n, 5}, true);
  }
}
