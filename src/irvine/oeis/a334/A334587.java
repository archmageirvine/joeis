package irvine.oeis.a334;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A334587 Perimeters of primitive Heronian triangles whose longest side length is prime.
 * @author Gregory Morse
 */
public class A334587 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A334587() {
    super(Selection.LONG_PRIME, Measure.PERIMETER);
  }
}
