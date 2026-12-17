package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221926 Number of nX3 arrays of occupancy after each element stays put or moves to some horizontal, diagonal or antidiagonal neighbor, without move-in move-out straight through or left turns.
 * @author Gregory Morse
 */
public class A221926 extends ArraySelector {

  /** Construct the sequence. */
  public A221926() {
    super(1, new TurnRestrictedOccupancies(false, true, true, true, false, false, true), 1, 1, n -> new int[] {n, 3}, true);
  }
}
