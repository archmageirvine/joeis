package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221901 Number of 4 X n arrays of occupancy after each element stays put or moves to some horizontal, vertical or antidiagonal neighbor, without move-in move-out straight through or left turns.
 * @author Gregory Morse
 */
public class A221901 extends ArraySelector {

  /** Construct the sequence. */
  public A221901() {
    super(1, new TurnRestrictedOccupancies(true, false, true, true, false, false, true), 1, 1, n -> new int[] {4, n}, true);
  }
}
