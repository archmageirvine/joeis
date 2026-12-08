package irvine.oeis.a224;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A224302 Sorted perimeters of primitive Heronian triangles.
 * @author Gregory Morse
 */
public class A224302 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A224302() {
    super(Selection.ALL, Measure.REPEATED_PERIMETER);
  }
}
