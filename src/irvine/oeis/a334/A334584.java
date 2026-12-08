package irvine.oeis.a334;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A334584 Perimeters of primitive Heronian triangles whose smallest side length is prime.
 * @author Gregory Morse
 */
public class A334584 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A334584() {
    super(Selection.SHORT_PRIME, Measure.PERIMETER);
  }
}
