package irvine.oeis.a321;

import irvine.oeis.FiniteSequence;
import irvine.oeis.array.GossetFaces;

/**
 * A321642 Number of (7-n)-faces of the 4_21 polytope.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A321642 extends FiniteSequence {

  /** Construct the sequence. */
  public A321642() {
    super(0, FINITE, GossetFaces.count(4, 2, 1));
  }
}
