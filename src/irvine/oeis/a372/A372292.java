package irvine.oeis.a372;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.a371.CollatzBinaryExpansion;

/**
 * A372292 Numbers that occur more than once in the odd bisection of A371094.
 * @author Gregory Morse
 */
public class A372292 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A372292() {
    super(1, 1, 2, k -> CollatzBinaryExpansion.oddPreimages(k) > 1);
  }
}
