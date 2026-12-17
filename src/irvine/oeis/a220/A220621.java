package irvine.oeis.a220;

import irvine.oeis.triangle.ReciprocalLinks;

/**
 * A220621 T(n,k)=Number of ways to reciprocally link elements of an nXk array either to themselves or to exactly one horizontal, diagonal and antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A220621 extends ReciprocalLinks {

  /** Construct the sequence. */
  public A220621() {
    super(HORIZONTAL | DIAGONAL | ANTIDIAGONAL, Rule.MATCHING);
  }
}
