package irvine.oeis.a220;

import irvine.oeis.triangle.ReciprocalLinks;

/**
 * A220602 T(n,k)=Number of ways to reciprocally link elements of an nXk array either to themselves or to exactly two horizontal, vertical and antidiagonal neighbors, without 3-loops.
 * @author Gregory Morse
 */
public class A220602 extends ReciprocalLinks {

  /** Construct the sequence. */
  public A220602() {
    super(HORIZONTAL | VERTICAL | ANTIDIAGONAL, Rule.NO_TRIANGLES);
  }
}
