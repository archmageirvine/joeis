package irvine.oeis.a220;

import irvine.oeis.triangle.ReciprocalLinks;

/**
 * A220725 T(n,k)=Number of ways to reciprocally link elements of an nXk array either to themselves or to exactly two horizontal, diagonal or antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A220725 extends ReciprocalLinks {

  /** Construct the sequence. */
  public A220725() {
    super(HORIZONTAL | DIAGONAL | ANTIDIAGONAL, Rule.CYCLES);
  }
}
