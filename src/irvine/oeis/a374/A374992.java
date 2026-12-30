package irvine.oeis.a374;

import irvine.oeis.SelfOrganizingListSequence;

/**
 * A374992 Total cost when the elements of the n-th composition (in standard order) are requested from a self-organizing list initialized to (1, 2, 3, ...), using the move-to-front updating strategy.
 * @author Gregory Morse
 */
public class A374992 extends SelfOrganizingListSequence {

  /** Construct the sequence. */
  public A374992() {
    super(Rule.FRONT, false);
  }
}
