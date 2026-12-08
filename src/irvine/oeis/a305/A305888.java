package irvine.oeis.a305;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A305888 Numbers that are the perimeter of a Heronian triangle, but not of a primitive Heronian triangle.
 * @author Gregory Morse
 */
public class A305888 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A305888() {
    super(Selection.SCALED_ONLY, Measure.PERIMETER);
  }
}
