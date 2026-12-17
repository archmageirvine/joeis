package irvine.oeis.a221;

import irvine.oeis.array.TurnRestrictedOccupancies;
import irvine.oeis.triangle.ArraySelector;

/**
 * A221775 Number of nX3 arrays of occupancy after each element stays put or moves to some king-move neighbor, without move-in move-out left turns.
 * @author Gregory Morse
 */
public class A221775 extends ArraySelector {

  /** Construct the sequence. */
  public A221775() {
    super(1, new TurnRestrictedOccupancies(true, true, true, true, true, false, true), 1, 1, n -> new int[] {n, 3}, true);
  }
}
