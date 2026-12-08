package irvine.oeis.a372;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.a371.CollatzBinaryExpansion;

/**
 * A372291 Numbers that occur exactly once in the odd bisection of A371094.
 * @author Gregory Morse
 */
public class A372291 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A372291() {
    super(1, 1, 2, k -> CollatzBinaryExpansion.oddPreimages(k) == 1);
  }
}
