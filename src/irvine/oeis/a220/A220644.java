package irvine.oeis.a220;

import irvine.oeis.triangle.ReciprocalLinks;

/**
 * A220644 T(n,k) = number of ways to reciprocally link elements of an n X k array either to themselves or to exactly one king-move neighbor.
 * @author Gregory Morse
 */
public class A220644 extends ReciprocalLinks {

  /** Construct the sequence. */
  public A220644() {
    super(KING, Rule.MATCHING);
  }
}
