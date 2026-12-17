package irvine.oeis.a220;

import irvine.oeis.triangle.ReciprocalLinks;

/**
 * A220562 T(n,k)=Number of ways to reciprocally link elements of an nXk array either to themselves or to exactly one horizontal or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A220562 extends ReciprocalLinks {

  /** Construct the sequence. */
  public A220562() {
    super(HORIZONTAL | ANTIDIAGONAL, Rule.MATCHING);
  }
}
