package irvine.oeis.a372;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.a371.CollatzBinaryExpansion;

/**
 * A372293 Odd numbers that do not occur in the odd bisection of A371094.
 * @author Gregory Morse
 */
public class A372293 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A372293() {
    super(1, 1, 2, k -> CollatzBinaryExpansion.oddPreimages(k) == 0);
  }
}
