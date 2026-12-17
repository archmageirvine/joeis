package irvine.oeis.a321;

import irvine.oeis.FiniteSequence;
import irvine.oeis.array.GossetFaces;

/**
 * A321639 Number of (6-n)-faces of the 2_31 polytope.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A321639 extends FiniteSequence {

  /** Construct the sequence. */
  public A321639() {
    super(0, FINITE, GossetFaces.count(2, 3, 1));
  }
}
