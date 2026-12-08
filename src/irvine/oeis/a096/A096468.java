package irvine.oeis.a096;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A096468 Perimeters of primitive Heronian triangles.
 * @author Gregory Morse
 */
public class A096468 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A096468() {
    super(Selection.ALL, Measure.PERIMETER);
  }
}
