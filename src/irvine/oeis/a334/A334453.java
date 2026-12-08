package irvine.oeis.a334;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A334453 Perimeters of primitive Heronian triangles whose middle side length is squarefree.
 * @author Gregory Morse
 */
public class A334453 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A334453() {
    super(Selection.MIDDLE_SQUAREFREE, Measure.PERIMETER);
  }
}
