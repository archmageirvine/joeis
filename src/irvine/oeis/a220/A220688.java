package irvine.oeis.a220;

import irvine.oeis.triangle.ReciprocalLinks;

/**
 * A220688 T(n,k)=Number of ways to reciprocally link elements of an nXk array either to themselves or to exactly two horizontal, vertical or antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A220688 extends ReciprocalLinks {

  /** Construct the sequence. */
  public A220688() {
    super(HORIZONTAL | VERTICAL | ANTIDIAGONAL, Rule.CYCLES);
  }
}
