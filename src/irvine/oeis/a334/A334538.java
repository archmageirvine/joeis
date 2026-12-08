package irvine.oeis.a334;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A334538 Perimeters of primitive Heronian triangles with squarefree side lengths.
 * @author Gregory Morse
 */
public class A334538 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A334538() {
    super(Selection.ALL_SQUAREFREE, Measure.PERIMETER);
  }
}
