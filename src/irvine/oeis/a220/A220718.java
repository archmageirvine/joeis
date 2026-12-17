package irvine.oeis.a220;

import irvine.oeis.triangle.ReciprocalLinks;

/**
 * A220718 T(n,k)=Number of ways to reciprocally link elements of an nXk array either to themselves or to exactly two king-move neighbors, without consecutive collinear links.
 * @author Gregory Morse
 */
public class A220718 extends ReciprocalLinks {

  /** Construct the sequence. */
  public A220718() {
    super(KING, Rule.TURNS);
  }
}
