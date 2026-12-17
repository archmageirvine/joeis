package irvine.oeis.a220;

import irvine.oeis.triangle.ReciprocalLinks;

/**
 * A220553 T(n,k)=Number of ways to reciprocally link elements of an nXk array either to themselves or to exactly one horizontal, vertical or antidiagonal neighbor.
 * @author Gregory Morse
 */
public class A220553 extends ReciprocalLinks {

  /** Construct the sequence. */
  public A220553() {
    super(HORIZONTAL | VERTICAL | ANTIDIAGONAL, Rule.MATCHING);
  }
}
