package irvine.oeis.a334;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A334586 Perimeters of primitive Heronian triangles whose middle side length is prime.
 * @author Gregory Morse
 */
public class A334586 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A334586() {
    super(Selection.MIDDLE_PRIME, Measure.PERIMETER);
  }
}
