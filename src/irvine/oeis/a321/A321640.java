package irvine.oeis.a321;

import irvine.oeis.FiniteSequence;
import irvine.oeis.array.GossetFaces;

/**
 * A321640 Number of (7-n)-faces of the 2_41 polytope.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A321640 extends FiniteSequence {

  /** Construct the sequence. */
  public A321640() {
    super(0, FINITE, GossetFaces.count(2, 4, 1));
  }
}
