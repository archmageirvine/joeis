package irvine.oeis.a331;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A331367 Perimeters of primitive Heronian triangles with mutually distinct side lengths.
 * @author Gregory Morse
 */
public class A331367 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A331367() {
    super(Selection.DISTINCT, Measure.PERIMETER);
  }
}
