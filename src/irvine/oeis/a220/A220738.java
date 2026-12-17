package irvine.oeis.a220;

import irvine.oeis.triangle.ReciprocalLinks;

/**
 * A220738 T(n,k)=Number of ways to reciprocally link elements of an nXk array either to themselves or to exactly two horizontal, diagonal and antidiagonal neighbors, without consecutive collinear links.
 * @author Gregory Morse
 */
public class A220738 extends ReciprocalLinks {

  /** Construct the sequence. */
  public A220738() {
    super(HORIZONTAL | DIAGONAL | ANTIDIAGONAL, Rule.TURNS);
  }
}
