package irvine.oeis.a375;

import irvine.oeis.SelfOrganizingListSequence;

/**
 * A375000 Position of the last requested element when the elements of the n-th composition (in standard order) are requested from a self-organizing list initialized to (1, 2, 3, ...), where a requested element at position i is moved to position floor((i+1)/2).
 * @author Gregory Morse
 */
public class A375000 extends SelfOrganizingListSequence {

  /** Construct the sequence. */
  public A375000() {
    super(Rule.HALF, true);
  }
}
