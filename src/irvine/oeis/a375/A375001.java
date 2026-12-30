package irvine.oeis.a375;

import irvine.oeis.SelfOrganizingListSequence;

/**
 * A375001 Square array read by antidiagonals: T(n,k) is the position of the last requested element when the elements of the k-th composition (in standard order) are requested from a self-organizing list initialized to (1, 2, 3, ...), using the move-ahead(n) updating strategy; n &gt;= 0, k &gt;= 1.
 * @author Gregory Morse
 */
public class A375001 extends SelfOrganizingListSequence {

  /** Construct the sequence. */
  public A375001() {
    super(Rule.MOVE_AHEAD, true);
  }
}
