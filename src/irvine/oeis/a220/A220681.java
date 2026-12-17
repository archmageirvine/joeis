package irvine.oeis.a220;

import irvine.oeis.triangle.ReciprocalLinks;

/**
 * A220681 T(n,k)=Number of ways to reciprocally link elements of an nXk array either to themselves or to exactly two horizontal, vertical and antidiagonal neighbors, without consecutive collinear links.
 * @author Gregory Morse
 */
public class A220681 extends ReciprocalLinks {

  /** Construct the sequence. */
  public A220681() {
    super(HORIZONTAL | VERTICAL | ANTIDIAGONAL, Rule.TURNS);
  }
}
