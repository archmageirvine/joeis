package irvine.oeis.a321;

import irvine.oeis.FiniteSequence;
import irvine.oeis.array.GossetFaces;

/**
 * A321636 Number of (5-n)-faces of the 2_21 polytope.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A321636 extends FiniteSequence {

  /** Construct the sequence. */
  public A321636() {
    super(0, FINITE, GossetFaces.count(2, 2, 1));
  }
}
