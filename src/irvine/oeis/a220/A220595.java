package irvine.oeis.a220;

import irvine.oeis.triangle.ReciprocalLinks;

/**
 * A220595 T(n,k) = Number of ways to reciprocally link elements of an n X k array either to themselves or to exactly two king-move neighbors.
 * @author Gregory Morse
 */
public class A220595 extends ReciprocalLinks {

  /** Construct the sequence. */
  public A220595() {
    super(KING, Rule.CYCLES);
  }
}
