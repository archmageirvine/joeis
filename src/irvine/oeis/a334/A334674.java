package irvine.oeis.a334;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A334674 Perimeters of nonprimitive Heronian triangles with mutually distinct side lengths.
 * @author Gregory Morse
 */
public class A334674 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A334674() {
    super(Selection.SCALED_DISTINCT, Measure.PERIMETER);
  }
}
