package irvine.oeis.a334;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A334589 Perimeters of nonprimitive Heronian triangles.
 * @author Gregory Morse
 */
public class A334589 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A334589() {
    super(Selection.SCALED, Measure.PERIMETER);
  }
}
