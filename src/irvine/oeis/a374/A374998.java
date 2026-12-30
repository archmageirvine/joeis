package irvine.oeis.a374;

import irvine.oeis.SelfOrganizingListSequence;

/**
 * A374998 Position of the last requested element when the elements of the n-th composition (in standard order) are requested from a self-organizing list initialized to (1, 2, 3, ...), using the transpose updating strategy.
 * @author Gregory Morse
 */
public class A374998 extends SelfOrganizingListSequence {

  /** Construct the sequence. */
  public A374998() {
    super(Rule.TRANSPOSE, true);
  }
}
