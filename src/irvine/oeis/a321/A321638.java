package irvine.oeis.a321;

import irvine.oeis.FiniteSequence;
import irvine.oeis.array.GossetFaces;

/**
 * A321638 Number of (7-n)-faces of the 1_42 polytope.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A321638 extends FiniteSequence {

  /** Construct the sequence. */
  public A321638() {
    super(0, FINITE, GossetFaces.count(1, 4, 2));
  }
}
