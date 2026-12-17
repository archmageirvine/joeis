package irvine.oeis.a321;

import irvine.oeis.FiniteSequence;
import irvine.oeis.array.GossetFaces;

/**
 * A321635 Number of (5-n)-faces of the 1_22 polytope.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A321635 extends FiniteSequence {

  /** Construct the sequence. */
  public A321635() {
    super(0, FINITE, GossetFaces.count(1, 2, 2));
  }
}
