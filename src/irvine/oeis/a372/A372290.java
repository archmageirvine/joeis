package irvine.oeis.a372;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.a371.CollatzBinaryExpansion;

/**
 * A372290 Numbers that occur in the odd bisection of A371094.
 * @author Gregory Morse
 */
public class A372290 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A372290() {
    super(1, 1, 2, k -> CollatzBinaryExpansion.oddPreimages(k) > 0);
  }
}
