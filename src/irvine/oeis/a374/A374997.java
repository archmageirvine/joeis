package irvine.oeis.a374;

import irvine.oeis.SelfOrganizingListSequence;

/**
 * A374997 Position of the last requested element when the elements of the n-th composition (in standard order) are requested from a self-organizing list initialized to (1, 2, 3, ...), using the move-to-front updating strategy.
 * @author Gregory Morse
 */
public class A374997 extends SelfOrganizingListSequence {

  /** Construct the sequence. */
  public A374997() {
    super(Rule.FRONT, true);
  }
}
