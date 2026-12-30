package irvine.oeis.a180;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a006.A006561;

/**
 * A180686 Positive integers k such that the number of intersections of diagonals in the interior of a regular k-gon is prime.
 * @author Gregory Morse
 */
public class A180686 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A180686() {
    super(1, 1, new A006561(), PRIME);
  }
}
