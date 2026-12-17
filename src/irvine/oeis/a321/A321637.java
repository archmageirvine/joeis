package irvine.oeis.a321;

import irvine.oeis.FiniteSequence;
import irvine.oeis.array.GossetFaces;

/**
 * A321637 Number of (6-n)-faces of the 1_32 polytope.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A321637 extends FiniteSequence {

  /** Construct the sequence. */
  public A321637() {
    super(0, FINITE, GossetFaces.count(1, 3, 2));
  }
}
