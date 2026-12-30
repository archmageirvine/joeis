package irvine.oeis.a374;

import irvine.oeis.SelfOrganizingListSequence;

/**
 * A374996 Square array read by antidiagonals: T(n,k) is the total cost when the elements of the k-th composition (in standard order) are requested from a self-organizing list initialized to (1, 2, 3, ...), using the move-ahead(n) updating strategy; n, k &gt;= 0.
 * @author Gregory Morse
 */
public class A374996 extends SelfOrganizingListSequence {

  /** Construct the sequence. */
  public A374996() {
    super(Rule.MOVE_AHEAD, false);
  }
}
