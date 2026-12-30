package irvine.oeis.a374;

import irvine.oeis.SelfOrganizingListSequence;

/**
 * A374999 Position of the last requested element when the elements of the n-th composition (in standard order) are requested from a self-organizing list initialized to (1, 2, 3, ...), using the frequency-count updating strategy.
 * @author Gregory Morse
 */
public class A374999 extends SelfOrganizingListSequence {

  /** Construct the sequence. */
  public A374999() {
    super(Rule.FREQUENCY, true);
  }
}
