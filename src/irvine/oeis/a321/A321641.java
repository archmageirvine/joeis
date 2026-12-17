package irvine.oeis.a321;

import irvine.oeis.FiniteSequence;
import irvine.oeis.array.GossetFaces;

/**
 * A321641 Number of (7-n)-faces of the 3_21 polytope.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A321641 extends FiniteSequence {

  /** Construct the sequence. */
  public A321641() {
    super(0, FINITE, GossetFaces.count(3, 2, 1));
  }
}
