package irvine.oeis.a374;

import irvine.oeis.SelfOrganizingListSequence;

/**
 * A374995 Total cost when the elements of the n-th composition (in standard order) are requested from a self-organizing list initialized to (1, 2, 3, ...), where a requested element at position i is moved to position floor((i+1)/2).
 * @author Gregory Morse
 */
public class A374995 extends SelfOrganizingListSequence {

  /** Construct the sequence. */
  public A374995() {
    super(Rule.HALF, false);
  }
}
