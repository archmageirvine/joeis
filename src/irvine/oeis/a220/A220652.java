package irvine.oeis.a220;

import irvine.oeis.triangle.ReciprocalLinks;

/**
 * A220652 T(n,k)=Number of ways to reciprocally link elements of an nXk array either to themselves or to exactly two king-move neighbors, without 3-loops.
 * @author Gregory Morse
 */
public class A220652 extends ReciprocalLinks {

  /** Construct the sequence. */
  public A220652() {
    super(KING, Rule.NO_TRIANGLES);
  }
}
